import { HttpHeaders } from '@angular/common/http';
import { Component, computed, effect, inject, signal, untracked } from '@angular/core';
import { toSignal } from '@angular/core/rxjs-interop';
import { ActivatedRoute, Data, ParamMap, Router, RouterLink } from '@angular/router';

import { FormsModule } from '@angular/forms';
import dayjs from 'dayjs/esm';
import { faSearch, faPaperclip, faChevronRight, faRotateLeft, faDownload, faInbox } from '@fortawesome/free-solid-svg-icons';
import { AccountService } from 'app/core/auth';
import { currentFolder, statusLabels } from '../document-folders';
import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { NgbModal } from '@ng-bootstrap/ng-bootstrap/modal';
import { NgbPagination } from '@ng-bootstrap/ng-bootstrap/pagination';
import { combineLatest, filter, firstValueFrom, map, tap } from 'rxjs';

import { DEFAULT_SORT_DATA, ITEMS_PER_PAGE, ITEM_DELETED_EVENT, PAGE_HEADER, SORT, TOTAL_COUNT_RESPONSE_HEADER } from 'app/config';
import { Alert, AlertError } from 'app/shared/alert';
import { FilterOptions, IFilterOption, IFilterOptions } from 'app/shared/filter';
import { SortByDirective, SortDirective, SortService, type SortState, sortStateSignal } from 'app/shared/sort';
import { VanBanDeleteDialog } from '../delete/van-ban-delete-dialog';
import { VanBanService } from '../service/van-ban.service';
import { IVanBan } from '../van-ban.model';

@Component({
  selector: 'jhi-van-ban',
  templateUrl: './van-ban.html',
  imports: [RouterLink, FontAwesomeModule, AlertError, Alert, SortDirective, SortByDirective, FormsModule, NgbPagination],
})
export class VanBan {
  readonly vanBans = signal<IVanBan[]>([]);

  sortState = sortStateSignal({});
  filters: IFilterOptions = new FilterOptions();

  readonly itemsPerPage = signal(ITEMS_PER_PAGE);
  readonly totalItems = signal(0);
  readonly page = signal(1);

  readonly router = inject(Router);
  protected readonly vanBanService = inject(VanBanService);
  // eslint-disable-next-line @typescript-eslint/member-ordering
  readonly isLoading = this.vanBanService.vanBansResource.isLoading;
  protected readonly activatedRoute = inject(ActivatedRoute);
  protected readonly activatedRouteState = toSignal(
    combineLatest([this.activatedRoute.queryParamMap, this.activatedRoute.data]).pipe(
      map(([queryParamMap, data]) => ({ queryParamMap, data })),
    ),
    { initialValue: { queryParamMap: this.activatedRoute.snapshot.queryParamMap, data: this.activatedRoute.snapshot.data } },
  );
  protected readonly sortService = inject(SortService);
  protected readonly filterOptions = toSignal(this.filters.filterChanges);
  protected modalService = inject(NgbModal);

  readonly icons = { faSearch, faPaperclip, faChevronRight, faRotateLeft, faDownload, faInbox };
  readonly labels = statusLabels;
  readonly folder = computed(() => currentFolder(this.activatedRouteState().queryParamMap));
  readonly status = computed(() => this.activatedRouteState().queryParamMap.get('filter[trangThai.equals]'));
  readonly isOutgoing = computed(() => this.folder()?.group.type === 'DI');
  readonly title = computed(() => this.folder()?.item.label ?? 'Danh sách văn bản');
  readonly selected = signal(new Set<number>());
  readonly busy = signal(false);
  readonly notice = signal('');
  readonly account = inject(AccountService).account;
  readonly bulkAction = computed(() => {
    const roles = this.account()?.authorities ?? [];
    if (!this.isOutgoing()) return undefined;
    if (this.status() === 'CHO_CAP_SO' && (roles.includes('ROLE_ADMIN') || roles.includes('ROLE_VAN_THU')))
      return { action: 'CAP_SO', label: 'Cấp số hàng loạt' };
    if (this.status() === 'CHO_LANH_DAO_PHE_DUYET' && (roles.includes('ROLE_ADMIN') || roles.includes('ROLE_LANH_DAO')))
      return { action: 'PHE_DUYET', label: 'Phê duyệt hàng loạt' };
    return undefined;
  });
  readonly deadlines = ['Quá hạn', 'Đến hạn', 'Sắp đến hạn'];
  readonly quick = computed(() => this.activatedRouteState().queryParamMap.get('deadline'));
  readonly hasError = this.vanBanService.vanBansResource.error;
  keyword = '';
  subject = '';
  reference = '';

  search(reset = false): void {
    this.router.navigate([], {
      relativeTo: this.activatedRoute,
      queryParamsHandling: 'merge',
      queryParams: {
        page: 1,
        'filter[keyword.contains]': reset ? null : this.keyword.trim() || null,
        'filter[trichYeu.contains]': reset ? null : this.subject.trim() || null,
        'filter[soKyHieu.contains]': reset ? null : this.reference.trim() || null,
        ...(reset ? { deadline: null } : {}),
      },
    });
    if (reset) this.keyword = this.subject = this.reference = '';
  }

  setDeadline(label: string): void {
    this.router.navigate([], {
      relativeTo: this.activatedRoute,
      queryParamsHandling: 'merge',
      queryParams: { page: 1, deadline: this.quick() === label ? null : label },
    });
  }

  select(id: number, checked: boolean): void {
    this.selected.update(ids => {
      const next = new Set(ids);
      if (checked) next.add(id);
      else next.delete(id);
      return next;
    });
  }

  selectPage(checked: boolean): void {
    this.selected.set(new Set(checked ? this.vanBans().map(doc => doc.id) : []));
  }

  exportSelection(): void {
    const records = this.vanBans().filter(doc => this.selected().has(doc.id));
    const rows = [
      ['Trích yếu', 'Số ký hiệu', 'Đơn vị', 'Trạng thái'],
      ...records.map(doc => [doc.trichYeu, doc.soKyHieu, doc.coQuanGui, doc.trangThai && statusLabels[doc.trangThai]]),
    ];
    const csv = rows
      .map(row =>
        row
          .map(value => {
            const text = String(value ?? '').replace(/"/g, '""');
            return '"' + (/^[=+@\-\t\r]/.test(text) ? "'" : '') + text + '"';
          })
          .join(','),
      )
      .join('\r\n');
    const url = URL.createObjectURL(new Blob(['\uFEFF', csv], { type: 'text/csv;charset=utf-8' }));
    const link = document.createElement('a');
    link.href = url;
    link.download = 'van-ban.csv';
    link.click();
    setTimeout(() => URL.revokeObjectURL(url), 1000);
  }

  async processSelection(): Promise<void> {
    const action = this.bulkAction();
    const ids = [...this.selected()];
    if (!action || !ids.length || this.busy() || !window.confirm(action.label + ' cho ' + ids.length + ' văn bản đã chọn?')) return;
    this.busy.set(true);
    let done = 0;
    try {
      for (const id of ids) {
        await firstValueFrom(this.vanBanService.applyWorkflowAction(id, { hanhDong: action.action }));
        this.select(id, false);
        done++;
      }
      this.notice.set('Đã xử lý ' + done + ' văn bản.');
    } catch {
      this.notice.set('Đã xử lý ' + done + '/' + ids.length + ' văn bản. Hãy kiểm tra trạng thái và quyền xử lý các văn bản còn lại.');
    } finally {
      this.busy.set(false);
      this.load();
    }
  }

  constructor() {
    effect(() => {
      const headers = this.vanBanService.vanBansResource.headers();
      if (headers) {
        this.fillComponentAttributesFromResponseHeader(headers);
      }
    });
    effect(() => {
      this.vanBans.set(this.fillComponentAttributesFromResponseBody([...this.vanBanService.vanBans()]));
    });
    effect(() => {
      const activatedRouteState = this.activatedRouteState();
      untracked(() => {
        // Only watch for route changes. Other signals should be ignored.
        this.fillComponentAttributeFromRoute(activatedRouteState.queryParamMap, activatedRouteState.data);
        this.load();
      });
    });

    effect(() => {
      const filterOptions = this.filterOptions();
      if (filterOptions) {
        untracked(() => {
          // Only watch for filter changes. Other signals should be ignored.
          this.handleNavigation(1, this.sortState(), filterOptions);
        });
      }
    });
  }

  trackId = (item: IVanBan): number => this.vanBanService.getVanBanIdentifier(item);

  delete(vanBan: IVanBan): void {
    const modalRef = this.modalService.open(VanBanDeleteDialog, { size: 'lg', backdrop: 'static' });
    modalRef.componentInstance.vanBan = vanBan;
    // unsubscribe not needed because closed completes on modal close
    modalRef.closed
      .pipe(
        filter(reason => reason === ITEM_DELETED_EVENT),
        tap(() => this.load()),
      )
      .subscribe();
  }

  load(): void {
    this.queryBackend();
  }

  navigateToWithComponentValues(event: SortState): void {
    this.handleNavigation(this.page(), event, this.filters.filterOptions);
  }

  navigateToPage(page: number): void {
    this.handleNavigation(page, this.sortState(), this.filters.filterOptions);
  }

  protected fillComponentAttributeFromRoute(params: ParamMap, data: Data): void {
    const page = params.get(PAGE_HEADER);
    this.page.set(Math.max(1, Number(page) || 1));
    this.itemsPerPage.set([10, 20, 50].includes(Number(params.get('size'))) ? Number(params.get('size')) : 10);
    this.keyword = params.get('filter[keyword.contains]') ?? '';
    this.subject = params.get('filter[trichYeu.contains]') ?? '';
    this.reference = params.get('filter[soKyHieu.contains]') ?? '';
    this.selected.set(new Set());
    this.notice.set('');
    this.sortState.set(this.sortService.parseSortParam(params.get(SORT) ?? data[DEFAULT_SORT_DATA]));
    this.filters.initializeFromParams(params);
  }

  protected fillComponentAttributesFromResponseBody(data: IVanBan[]): IVanBan[] {
    return data;
  }

  protected fillComponentAttributesFromResponseHeader(headers: HttpHeaders): void {
    this.totalItems.set(Number(headers.get(TOTAL_COUNT_RESPONSE_HEADER)));
  }

  protected queryBackend(): void {
    const pageToLoad: number = this.page();
    const queryObject: any = {
      page: pageToLoad - 1,
      size: this.itemsPerPage(),
      eagerload: true,
      sort: this.sortService.buildSortParam(this.sortState()),
    };
    for (const filterOption of this.filters.filterOptions) {
      queryObject[filterOption.name] = filterOption.values;
    }
    const today = dayjs();
    switch (this.quick()) {
      case 'Quá hạn':
        queryObject['hanXuLy.lessThan'] = today.format('YYYY-MM-DD');
        break;
      case 'Đến hạn':
        queryObject['hanXuLy.equals'] = today.format('YYYY-MM-DD');
        break;
      case 'Sắp đến hạn':
        queryObject['hanXuLy.greaterThan'] = today.format('YYYY-MM-DD');
        queryObject['hanXuLy.lessThanOrEqual'] = today.add(7, 'day').format('YYYY-MM-DD');
        break;
    }
    this.vanBanService.vanBansParams.set(queryObject);
  }

  protected handleNavigation(page: number, sortState: SortState, filterOptions?: IFilterOption[]): void {
    const queryParamsObj: any = {
      page,
      size: this.itemsPerPage(),
      sort: this.sortService.buildSortParam(sortState),
    };

    if (filterOptions) {
      for (const filterOption of filterOptions) {
        queryParamsObj[filterOption.nameAsQueryParam()] = filterOption.values;
      }
    }

    this.router.navigate(['./'], {
      relativeTo: this.activatedRoute,
      queryParams: { ...queryParamsObj, deadline: this.quick() },
    });
  }
}
