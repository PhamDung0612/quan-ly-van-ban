import { beforeEach, describe, expect, it, vi } from 'vitest';
import { HttpResponse } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { Subject, from, of } from 'rxjs';

import { VanBanService } from 'app/entities/van-ban/service/van-ban.service';
import { IVanBan } from 'app/entities/van-ban/van-ban.model';
import { TepDinhKemService } from '../service/tep-dinh-kem.service';
import { ITepDinhKem } from '../tep-dinh-kem.model';

import { TepDinhKemFormService } from './tep-dinh-kem-form.service';
import { TepDinhKemUpdate } from './tep-dinh-kem-update';

describe('TepDinhKem Management Update Component', () => {
  let comp: TepDinhKemUpdate;
  let fixture: ComponentFixture<TepDinhKemUpdate>;
  let activatedRoute: ActivatedRoute;
  let tepDinhKemFormService: TepDinhKemFormService;
  let tepDinhKemService: TepDinhKemService;
  let vanBanService: VanBanService;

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

    fixture = TestBed.createComponent(TepDinhKemUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    tepDinhKemFormService = TestBed.inject(TepDinhKemFormService);
    tepDinhKemService = TestBed.inject(TepDinhKemService);
    vanBanService = TestBed.inject(VanBanService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call VanBan query and add missing value', () => {
      const tepDinhKem: ITepDinhKem = { id: 13673 };
      const vanBan: IVanBan = { id: 14904 };
      tepDinhKem.vanBan = vanBan;

      const vanBanCollection: IVanBan[] = [{ id: 14904 }];
      vi.spyOn(vanBanService, 'query').mockReturnValue(of(new HttpResponse({ body: vanBanCollection })));
      const additionalVanBans = [vanBan];
      const expectedCollection: IVanBan[] = [...additionalVanBans, ...vanBanCollection];
      vi.spyOn(vanBanService, 'addVanBanToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ tepDinhKem });
      comp.ngOnInit();

      expect(vanBanService.query).toHaveBeenCalled();
      expect(vanBanService.addVanBanToCollectionIfMissing).toHaveBeenCalledWith(
        vanBanCollection,
        ...additionalVanBans.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.vanBansSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const tepDinhKem: ITepDinhKem = { id: 13673 };
      const vanBan: IVanBan = { id: 14904 };
      tepDinhKem.vanBan = vanBan;

      activatedRoute.data = of({ tepDinhKem });
      comp.ngOnInit();

      expect(comp.vanBansSharedCollection()).toContainEqual(vanBan);
      expect(comp.tepDinhKem).toEqual(tepDinhKem);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<ITepDinhKem>();
      const tepDinhKem = { id: 4448 };
      vi.spyOn(tepDinhKemFormService, 'getTepDinhKem').mockReturnValue(tepDinhKem);
      vi.spyOn(tepDinhKemService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ tepDinhKem });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(tepDinhKem);
      saveSubject.complete();

      // THEN
      expect(tepDinhKemFormService.getTepDinhKem).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(tepDinhKemService.update).toHaveBeenCalledWith(expect.objectContaining(tepDinhKem));
      expect(comp.isSaving()).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<ITepDinhKem>();
      const tepDinhKem = { id: 4448 };
      vi.spyOn(tepDinhKemFormService, 'getTepDinhKem').mockReturnValue({ id: null });
      vi.spyOn(tepDinhKemService, 'create').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ tepDinhKem: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.next(tepDinhKem);
      saveSubject.complete();

      // THEN
      expect(tepDinhKemFormService.getTepDinhKem).toHaveBeenCalled();
      expect(tepDinhKemService.create).toHaveBeenCalled();
      expect(comp.isSaving()).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<ITepDinhKem>();
      const tepDinhKem = { id: 4448 };
      vi.spyOn(tepDinhKemService, 'update').mockReturnValue(saveSubject);
      vi.spyOn(comp, 'previousState');
      activatedRoute.data = of({ tepDinhKem });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving()).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(tepDinhKemService.update).toHaveBeenCalled();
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
  });
});
