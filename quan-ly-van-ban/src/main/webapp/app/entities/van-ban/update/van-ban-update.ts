import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { NgbInputDatepicker } from '@ng-bootstrap/ng-bootstrap/datepicker';
import { Observable, finalize, map } from 'rxjs';

import { LoaiVanBan } from 'app/entities/enumerations/loai-van-ban.model';
import { TrangThaiVanBan } from 'app/entities/enumerations/trang-thai-van-ban.model';
import { UserService } from 'app/entities/user/service/user.service';
import { IUser } from 'app/entities/user/user.model';
import { AlertError } from 'app/shared/alert';
import { VanBanService } from '../service/van-ban.service';
import { IVanBan } from '../van-ban.model';

import { VanBanFormGroup, VanBanFormService } from './van-ban-form.service';

@Component({
  selector: 'jhi-van-ban-update',
  templateUrl: './van-ban-update.html',
  imports: [FontAwesomeModule, AlertError, ReactiveFormsModule, NgbInputDatepicker],
})
export class VanBanUpdate implements OnInit {
  readonly isSaving = signal(false);
  vanBan: IVanBan | null = null;
  loaiVanBanValues = Object.keys(LoaiVanBan);
  trangThaiVanBanValues = Object.keys(TrangThaiVanBan);

  usersSharedCollection = signal<IUser[]>([]);
  vanBansSharedCollection = signal<IVanBan[]>([]);

  protected vanBanService = inject(VanBanService);
  protected vanBanFormService = inject(VanBanFormService);
  protected userService = inject(UserService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: VanBanFormGroup = this.vanBanFormService.createVanBanFormGroup();

  compareUser = (o1: IUser | null, o2: IUser | null): boolean => this.userService.compareUser(o1, o2);

  compareVanBan = (o1: IVanBan | null, o2: IVanBan | null): boolean => this.vanBanService.compareVanBan(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ vanBan }) => {
      this.vanBan = vanBan;
      if (vanBan) {
        this.updateForm(vanBan);
      } else {
        const params = this.activatedRoute.snapshot.queryParamMap;
        const type = params?.get('loai') as LoaiVanBan;
        const status = params?.get('trangThai') as TrangThaiVanBan;
        if (Object.values(LoaiVanBan).includes(type)) this.editForm.controls.loai.setValue(type);
        if (Object.values(TrangThaiVanBan).includes(status)) this.editForm.controls.trangThai.setValue(status);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving.set(true);
    const vanBan = this.vanBanFormService.getVanBan(this.editForm);
    if (vanBan.id === null) {
      this.subscribeToSaveResponse(this.vanBanService.create(vanBan));
    } else {
      this.subscribeToSaveResponse(this.vanBanService.update(vanBan));
    }
  }

  protected subscribeToSaveResponse(result: Observable<IVanBan | null>): void {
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

  protected updateForm(vanBan: IVanBan): void {
    this.vanBan = vanBan;
    this.vanBanFormService.resetForm(this.editForm, vanBan);

    this.usersSharedCollection.update(users =>
      this.userService.addUserToCollectionIfMissing<IUser>(users, vanBan.nguoiTao, vanBan.nguoiPhuTrach),
    );
    this.vanBansSharedCollection.update(vanBans =>
      this.vanBanService.addVanBanToCollectionIfMissing<IVanBan>(vanBans, vanBan.vanBanDenDuocTraLoi),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.userService
      .query()
      .pipe(map((res: HttpResponse<IUser[]>) => res.body ?? []))
      .pipe(
        map((users: IUser[]) =>
          this.userService.addUserToCollectionIfMissing<IUser>(users, this.vanBan?.nguoiTao, this.vanBan?.nguoiPhuTrach),
        ),
      )
      .subscribe((users: IUser[]) => this.usersSharedCollection.set(users));

    this.vanBanService
      .query()
      .pipe(map((res: HttpResponse<IVanBan[]>) => res.body ?? []))
      .pipe(
        map((vanBans: IVanBan[]) => this.vanBanService.addVanBanToCollectionIfMissing<IVanBan>(vanBans, this.vanBan?.vanBanDenDuocTraLoi)),
      )
      .subscribe((vanBans: IVanBan[]) => this.vanBansSharedCollection.set(vanBans));
  }
}
