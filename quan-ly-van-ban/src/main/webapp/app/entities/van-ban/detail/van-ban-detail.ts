import { HttpClient } from '@angular/common/http';
import { Component, OnInit, inject, input, signal } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';

import { Alert, AlertError } from 'app/shared/alert';
import { FormatMediumDatePipe, FormatMediumDatetimePipe } from 'app/shared/date';
import { IVanBan } from '../van-ban.model';
import { VanBanService } from '../service/van-ban.service';
import { AccountService } from 'app/core/auth/account.service';
import { serverApiUrl } from 'app/config';

interface TaiKhoanCongKhai {
  id: number;
  login: string;
}

@Component({
  selector: 'jhi-van-ban-detail',
  templateUrl: './van-ban-detail.html',
  imports: [FontAwesomeModule, Alert, AlertError, RouterLink, FormatMediumDatetimePipe, FormatMediumDatePipe],
})
export class VanBanDetail implements OnInit {
  readonly vanBan = input<IVanBan | null>(null);
  readonly taiKhoan = inject(AccountService).account;
  readonly danhSachTaiKhoan = signal<TaiKhoanCongKhai[]>([]);
  readonly nguoiPhuTrachId = signal<number | null>(null);
  readonly ghiChu = signal('');
  readonly dangXuLy = signal(false);
  readonly thongBao = signal('');
  private readonly http = inject(HttpClient);
  private readonly vanBanService = inject(VanBanService);

  ngOnInit(): void {
    this.http.get<TaiKhoanCongKhai[]>(`${serverApiUrl}api/users?page=0&size=200&sort=id,asc`).subscribe({
      next: users => this.danhSachTaiKhoan.set(users),
    });
  }

  coVaiTro(...vaiTros: string[]): boolean {
    const authorities = this.taiKhoan()?.authorities ?? [];
    return authorities.includes('ROLE_ADMIN') || vaiTros.some(role => authorities.includes(role));
  }

  thucHien(hanhDong: string): void {
    const vanBan = this.vanBan();
    if (!vanBan) return;
    this.dangXuLy.set(true);
    this.thongBao.set('');
    this.vanBanService.applyWorkflowAction(vanBan.id, {
      hanhDong,
      nguoiPhuTrachId: this.nguoiPhuTrachId(),
      ghiChu: this.ghiChu() || null,
    }).subscribe({
      next: () => globalThis.location.reload(),
      error: err => {
        this.thongBao.set(err?.error?.detail ?? err?.error?.title ?? 'Không thể thực hiện thao tác. Vui lòng kiểm tra vai trò và trạng thái văn bản.');
        this.dangXuLy.set(false);
      },
    });
  }

  previousState(): void {
    globalThis.history.back();
  }
}
