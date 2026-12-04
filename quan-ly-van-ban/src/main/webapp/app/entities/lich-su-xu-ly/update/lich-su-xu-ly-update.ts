import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { Observable, finalize, map } from 'rxjs';

import { HanhDongXuLy } from 'app/entities/enumerations/hanh-dong-xu-ly.model';
import { TrangThaiVanBan } from 'app/entities/enumerations/trang-thai-van-ban.model';
import { UserService } from 'app/entities/user/service/user.service';
import { IUser } from 'app/entities/user/user.model';
import { VanBanService } from 'app/entities/van-ban/service/van-ban.service';
import { IVanBan } from 'app/entities/van-ban/van-ban.model';
import { AlertError } from 'app/shared/alert';
import { ILichSuXuLy } from '../lich-su-xu-ly.model';
import { LichSuXuLyService } from '../service/lich-su-xu-ly.service';

import { LichSuXuLyFormGroup, LichSuXuLyFormService } from './lich-su-xu-ly-form.service';

@Component({
  selector: 'jhi-lich-su-xu-ly-update',
  templateUrl: './lich-su-xu-ly-update.html',
  imports: [FontAwesomeModule, AlertError, ReactiveFormsModule],
})
export class LichSuXuLyUpdate implements OnInit {
  readonly isSaving = signal(false);
  lichSuXuLy: ILichSuXuLy | null = null;
  hanhDongXuLyValues = Object.keys(HanhDongXuLy);
  trangThaiVanBanValues = Object.keys(TrangThaiVanBan);

  vanBansSharedCollection = signal<IVanBan[]>([]);
  usersSharedCollection = signal<IUser[]>([]);

  protected lichSuXuLyService = inject(LichSuXuLyService);
  protected lichSuXuLyFormService = inject(LichSuXuLyFormService);
  protected vanBanService = inject(VanBanService);
  protected userService = inject(UserService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: LichSuXuLyFormGroup = this.lichSuXuLyFormService.createLichSuXuLyFormGroup();

  compareVanBan = (o1: IVanBan | null, o2: IVanBan | null): boolean => this.vanBanService.compareVanBan(o1, o2);

  compareUser = (o1: IUser | null, o2: IUser | null): boolean => this.userService.compareUser(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ lichSuXuLy }) => {
      this.lichSuXuLy = lichSuXuLy;
      if (lichSuXuLy) {
        this.updateForm(lichSuXuLy);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving.set(true);
    const lichSuXuLy = this.lichSuXuLyFormService.getLichSuXuLy(this.editForm);
    if (lichSuXuLy.id === null) {
      this.subscribeToSaveResponse(this.lichSuXuLyService.create(lichSuXuLy));
    } else {
      this.subscribeToSaveResponse(this.lichSuXuLyService.update(lichSuXuLy));
    }
  }

  protected subscribeToSaveResponse(result: Observable<ILichSuXuLy | null>): void {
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

  protected updateForm(lichSuXuLy: ILichSuXuLy): void {
    this.lichSuXuLy = lichSuXuLy;
    this.lichSuXuLyFormService.resetForm(this.editForm, lichSuXuLy);

    this.vanBansSharedCollection.update(vanBans => this.vanBanService.addVanBanToCollectionIfMissing<IVanBan>(vanBans, lichSuXuLy.vanBan));
    this.usersSharedCollection.update(users => this.userService.addUserToCollectionIfMissing<IUser>(users, lichSuXuLy.nguoiThucHien));
  }

  protected loadRelationshipsOptions(): void {
    this.vanBanService
      .query()
      .pipe(map((res: HttpResponse<IVanBan[]>) => res.body ?? []))
      .pipe(map((vanBans: IVanBan[]) => this.vanBanService.addVanBanToCollectionIfMissing<IVanBan>(vanBans, this.lichSuXuLy?.vanBan)))
      .subscribe((vanBans: IVanBan[]) => this.vanBansSharedCollection.set(vanBans));

    this.userService
      .query()
      .pipe(map((res: HttpResponse<IUser[]>) => res.body ?? []))
      .pipe(map((users: IUser[]) => this.userService.addUserToCollectionIfMissing<IUser>(users, this.lichSuXuLy?.nguoiThucHien)))
      .subscribe((users: IUser[]) => this.usersSharedCollection.set(users));
  }
}
