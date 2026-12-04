import { beforeEach, describe, expect, it, vi } from 'vitest';
import { HttpResponse } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { Subject, from, of } from 'rxjs';

import { UserService } from 'app/entities/user/service/user.service';
import { IUser } from 'app/entities/user/user.model';
import { VanBanService } from '../service/van-ban.service';
import { IVanBan } from '../van-ban.model';

import { VanBanFormService } from './van-ban-form.service';
import { VanBanUpdate } from './van-ban-update';

describe('VanBan Management Update Component', () => {
  let comp: VanBanUpdate;
  let fixture: ComponentFixture<VanBanUpdate>;
  let activatedRoute: ActivatedRoute;
  let vanBanFormService: VanBanFormService;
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

    fixture = TestBed.createComponent(VanBanUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    vanBanFormService = TestBed.inject(VanBanFormService);
    vanBanService = TestBed.inject(VanBanService);
    userService = TestBed.inject(UserService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call User query and add missing value', () => {
      const vanBan: IVanBan = { id: 29923 };
      const nguoiTao: IUser = { id: 3944 };
      vanBan.nguoiTao = nguoiTao;
      const nguoiPhuTrach: IUser = { id: 3944 };
      vanBan.nguoiPhuTrach = nguoiPhuTrach;

      const userCollection: IUser[] = [{ id: 3944 }];
      vi.spyOn(userService, 'query').mockReturnValue(of(new HttpResponse({ body: userCollection })));
      const additionalUsers = [nguoiTao, nguoiPhuTrach];
      const expectedCollection: IUser[] = [...additionalUsers, ...userCollection];
      vi.spyOn(userService, 'addUserToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ vanBan });
      comp.ngOnInit();

      expect(userService.query).toHaveBeenCalled();
      expect(userService.addUserToCollectionIfMissing).toHaveBeenCalledWith(
        userCollection,
        ...additionalUsers.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.usersSharedCollection()).toEqual(expectedCollection);
    });

    it('should call VanBan query and add missing value', () => {
      const vanBan: IVanBan = { id: 29923 };
      const vanBanDenDuocTraLoi: IVanBan = { id: 14904 };
      vanBan.vanBanDenDuocTraLoi = vanBanDenDuocTraLoi;

      const vanBanCollection: IVanBan[] = [{ id: 14904 }];
      vi.spyOn(vanBanService, 'query').mockReturnValue(of(new HttpResponse({ body: vanBanCollection })));
      const additionalVanBans = [vanBanDenDuocTraLoi];
      const expectedCollection: IVanBan[] = [...additionalVanBans, ...vanBanCollection];
      vi.spyOn(vanBanService, 'addVanBanToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ vanBan });
      comp.ngOnInit();

      expect(vanBanService.query).toHaveBeenCalled();
      expect(vanBanService.addVanBanToCollectionIfMissing).toHaveBeenCalledWith(
        vanBanCollection,
        ...additionalVanBans.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.vanBansSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const vanBan: IVanBan = { id: 29923 };
      const nguoiTao: IUser = { id: 3944 };
      vanBan.nguoiTao = nguoiTao;
      const nguoiPhuTrach: IUser = { id: 3944 };
      vanBan.nguoiPhuTrach = nguoiPhuTrach;
      const vanBanDenDuocTraLoi: IVanBan = { id: 14904 };
      vanBan.vanBanDenDuocTraLoi = vanBanDenDuocTraLoi;

      activatedRoute.data = of({ vanBan });
      comp.ngOnInit();

      expect(comp.usersSharedCollection()).toContainEqual(nguoiTao);
      expect(comp.usersSharedCollection()).toContainEqual(nguoiPhuTrach);
      expect(comp.vanBansSharedCollection()).toContainEqual(vanBanDenDuocTraLoi);
      expect(comp.vanBan).toEqual(vanBan);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<IVanBan>();
      const vanBan = { id: 14904 };
      vi.spyOn(vanBanFormService, 'getVanBan').mockReturnValue(vanBan);
      vi.spyOn(vanBanService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ vanBan });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(vanBan);
      saveSubject.complete();

      // THEN
      expect(vanBanFormService.getVanBan).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(vanBanService.update).toHaveBeenCalledWith(expect.objectContaining(vanBan));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<IVanBan>();
      const vanBan = { id: 14904 };
      vi.spyOn(vanBanFormService, 'getVanBan').mockReturnValue({ id: null });
      vi.spyOn(vanBanService, 'create').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ vanBan: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(vanBan);
      saveSubject.complete();

      // THEN
      expect(vanBanFormService.getVanBan).toHaveBeenCalled();
      expect(vanBanService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<IVanBan>();
      const vanBan = { id: 14904 };
      vi.spyOn(vanBanService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ vanBan });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(vanBanService.update).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareUser', () => {
      it('should forward to userService', () => {
        const entity = { id: 3944 };
        const entity2 = { id: 6275 };
        vi.spyOn(userService, 'compareUser');
        comp.compareUser(entity, entity2);
        expect(userService.compareUser).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareVanBan', () => {
      it('should forward to vanBanService', () => {
        const entity = { id: 14904 };
        const entity2 = { id: 29923 };
        vi.spyOn(vanBanService, 'compareVanBan');
        comp.compareVanBan(entity, entity2);
        expect(vanBanService.compareVanBan).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
