import { beforeEach, describe, expect, it, vi } from 'vitest';
import { HttpResponse } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { Subject, from, of } from 'rxjs';

import { UserService } from 'app/entities/user/service/user.service';
import { IUser } from 'app/entities/user/user.model';
import { VanBanService } from 'app/entities/van-ban/service/van-ban.service';
import { IVanBan } from 'app/entities/van-ban/van-ban.model';
import { ILichSuXuLy } from '../lich-su-xu-ly.model';
import { LichSuXuLyService } from '../service/lich-su-xu-ly.service';

import { LichSuXuLyFormService } from './lich-su-xu-ly-form.service';
import { LichSuXuLyUpdate } from './lich-su-xu-ly-update';

describe('LichSuXuLy Management Update Component', () => {
  let comp: LichSuXuLyUpdate;
  let fixture: ComponentFixture<LichSuXuLyUpdate>;
  let activatedRoute: ActivatedRoute;
  let lichSuXuLyFormService: LichSuXuLyFormService;
  let lichSuXuLyService: LichSuXuLyService;
  let vanBanService: VanBanService;
  let userService: UserService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [
        provideHttpClientTesting(),
        {
          provide: ActivatedRoute,
          useValue: {
            params: from([{}]),
          },
        },
      ],
    });

    fixture = TestBed.createComponent(LichSuXuLyUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    lichSuXuLyFormService = TestBed.inject(LichSuXuLyFormService);
    lichSuXuLyService = TestBed.inject(LichSuXuLyService);
    vanBanService = TestBed.inject(VanBanService);
    userService = TestBed.inject(UserService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call VanBan query and add missing value', () => {
      const lichSuXuLy: ILichSuXuLy = { id: 9643 };
      const vanBan: IVanBan = { id: 14904 };
      lichSuXuLy.vanBan = vanBan;

      const vanBanCollection: IVanBan[] = [{ id: 14904 }];
      vi.spyOn(vanBanService, 'query').mockReturnValue(of(new HttpResponse({ body: vanBanCollection })));
      const additionalVanBans = [vanBan];
      const expectedCollection: IVanBan[] = [...additionalVanBans, ...vanBanCollection];
      vi.spyOn(vanBanService, 'addVanBanToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ lichSuXuLy });
      comp.ngOnInit();

      expect(vanBanService.query).toHaveBeenCalled();
      expect(vanBanService.addVanBanToCollectionIfMissing).toHaveBeenCalledWith(
        vanBanCollection,
        ...additionalVanBans.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.vanBansSharedCollection()).toEqual(expectedCollection);
    });

    it('should call User query and add missing value', () => {
      const lichSuXuLy: ILichSuXuLy = { id: 9643 };
      const nguoiThucHien: IUser = { id: 3944 };
      lichSuXuLy.nguoiThucHien = nguoiThucHien;

      const userCollection: IUser[] = [{ id: 3944 }];
      vi.spyOn(userService, 'query').mockReturnValue(of(new HttpResponse({ body: userCollection })));
      const additionalUsers = [nguoiThucHien];
      const expectedCollection: IUser[] = [...additionalUsers, ...userCollection];
      vi.spyOn(userService, 'addUserToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ lichSuXuLy });
      comp.ngOnInit();

      expect(userService.query).toHaveBeenCalled();
      expect(userService.addUserToCollectionIfMissing).toHaveBeenCalledWith(
        userCollection,
        ...additionalUsers.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.usersSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const lichSuXuLy: ILichSuXuLy = { id: 9643 };
      const vanBan: IVanBan = { id: 14904 };
      lichSuXuLy.vanBan = vanBan;
      const nguoiThucHien: IUser = { id: 3944 };
      lichSuXuLy.nguoiThucHien = nguoiThucHien;

      activatedRoute.data = of({ lichSuXuLy });
      comp.ngOnInit();

      expect(comp.vanBansSharedCollection()).toContainEqual(vanBan);
      expect(comp.usersSharedCollection()).toContainEqual(nguoiThucHien);
      expect(comp.lichSuXuLy).toEqual(lichSuXuLy);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<ILichSuXuLy>();
      const lichSuXuLy = { id: 2862 };
      vi.spyOn(lichSuXuLyFormService, 'getLichSuXuLy').mockReturnValue(lichSuXuLy);
      vi.spyOn(lichSuXuLyService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ lichSuXuLy });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(lichSuXuLy);
      saveSubject.complete();

      // THEN
      expect(lichSuXuLyFormService.getLichSuXuLy).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(lichSuXuLyService.update).toHaveBeenCalledWith(expect.objectContaining(lichSuXuLy));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<ILichSuXuLy>();
      const lichSuXuLy = { id: 2862 };
      vi.spyOn(lichSuXuLyFormService, 'getLichSuXuLy').mockReturnValue({ id: null });
      vi.spyOn(lichSuXuLyService, 'create').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ lichSuXuLy: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(lichSuXuLy);
      saveSubject.complete();

      // THEN
      expect(lichSuXuLyFormService.getLichSuXuLy).toHaveBeenCalled();
      expect(lichSuXuLyService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<ILichSuXuLy>();
      const lichSuXuLy = { id: 2862 };
      vi.spyOn(lichSuXuLyService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ lichSuXuLy });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(lichSuXuLyService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareVanBan', () => {
      it('should forward to vanBanService', () => {
        const entity = { id: 14904 };
        const entity2 = { id: 29923 };
        vi.spyOn(vanBanService, 'compareVanBan');
        comp.compareVanBan(entity, entity2);
        expect(vanBanService.compareVanBan).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareUser', () => {
      it('should forward to userService', () => {
        const entity = { id: 3944 };
        const entity2 = { id: 6275 };
        vi.spyOn(userService, 'compareUser');
        comp.compareUser(entity, entity2);
        expect(userService.compareUser).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
