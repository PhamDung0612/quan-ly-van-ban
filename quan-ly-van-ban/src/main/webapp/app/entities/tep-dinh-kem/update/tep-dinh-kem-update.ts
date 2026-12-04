import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { Observable, finalize, map } from 'rxjs';

import { VanBanService } from 'app/entities/van-ban/service/van-ban.service';
import { IVanBan } from 'app/entities/van-ban/van-ban.model';
import { AlertError } from 'app/shared/alert';
import { TepDinhKemService } from '../service/tep-dinh-kem.service';
import { ITepDinhKem } from '../tep-dinh-kem.model';

import { TepDinhKemFormGroup, TepDinhKemFormService } from './tep-dinh-kem-form.service';

@Component({
  selector: 'jhi-tep-dinh-kem-update',
  templateUrl: './tep-dinh-kem-update.html',
  imports: [FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class TepDinhKemUpdate implements OnInit {
  readonly isSaving = signal(false);
  tepDinhKem: ITepDinhKem | null = null;

  vanBansSharedCollection = signal<IVanBan[]>([]);

  protected tepDinhKemService = inject(TepDinhKemService);
  protected tepDinhKemFormService = inject(TepDinhKemFormService);
  protected vanBanService = inject(VanBanService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: TepDinhKemFormGroup = this.tepDinhKemFormService.createTepDinhKemFormGroup();

  compareVanBan = (o1: IVanBan | null, o2: IVanBan | null): boolean => this.vanBanService.compareVanBan(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ tepDinhKem }) => {
      this.tepDinhKem = tepDinhKem;
      if (tepDinhKem) {
        this.updateForm(tepDinhKem);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving.set(true);
    const tepDinhKem = this.tepDinhKemFormService.getTepDinhKem(this.editForm);
    if (tepDinhKem.id === null) {
      this.subscribeToSaveResponse(this.tepDinhKemService.create(tepDinhKem));
    } else {
      this.subscribeToSaveResponse(this.tepDinhKemService.update(tepDinhKem));
    }
  }

  protected subscribeToSaveResponse(result: Observable<ITepDinhKem | null>): void {
    result.pipe(finalize(() => this.onSaveFinalize())).subscribe({
      next: () => this.onSaveSuccess(),
      error: () => this.onSaveError(),
    });
  }

  protected onSaveSuccess(): void {
    this.previousState();
  }

  protected onSaveError(): void {
    // Api for inheritance.
  }

  protected onSaveFinalize(): void {
    this.isSaving.set(false);
  }

  protected updateForm(tepDinhKem: ITepDinhKem): void {
    this.tepDinhKem = tepDinhKem;
    this.tepDinhKemFormService.resetForm(this.editForm, tepDinhKem);

    this.vanBansSharedCollection.update(vanBans => this.vanBanService.addVanBanToCollectionIfMissing<IVanBan>(vanBans, tepDinhKem.vanBan));
  }

  protected loadRelationshipsOptions(): void {
    this.vanBanService
      .query()
      .pipe(map((res: HttpResponse<IVanBan[]>) => res.body ?? []))
      .pipe(map((vanBans: IVanBan[]) => this.vanBanService.addVanBanToCollectionIfMissing<IVanBan>(vanBans, this.tepDinhKem?.vanBan)))
      .subscribe((vanBans: IVanBan[]) => this.vanBansSharedCollection.set(vanBans));
  }
}
