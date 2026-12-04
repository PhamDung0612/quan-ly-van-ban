import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../van-ban.test-samples';

import { VanBanFormService } from './van-ban-form.service';

describe('VanBan Form Service', () => {
  let service: VanBanFormService;

  beforeEach(() => {
    service = TestBed.inject(VanBanFormService);
  });

  describe('Service methods', () => {
    describe('createVanBanFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createVanBanFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            trichYeu: expect.any(Object),
            soKyHieu: expect.any(Object),
            soVaoSo: expect.any(Object),
            soDi: expect.any(Object),
            loai: expect.any(Object),
            trangThai: expect.any(Object),
            coQuanGui: expect.any(Object),
            noiNhan: expect.any(Object),
            ngayDen: expect.any(Object),
            ngayPhatHanh: expect.any(Object),
            hanXuLy: expect.any(Object),
            ngayTao: expect.any(Object),
            nguoiTao: expect.any(Object),
            nguoiPhuTrach: expect.any(Object),
            vanBanDenDuocTraLoi: expect.any(Object),
          }),
        );
      });

      it('passing IVanBan should create a new form with FormGroup', () => {
        const formGroup = service.createVanBanFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            trichYeu: expect.any(Object),
            soKyHieu: expect.any(Object),
            soVaoSo: expect.any(Object),
            soDi: expect.any(Object),
            loai: expect.any(Object),
            trangThai: expect.any(Object),
            coQuanGui: expect.any(Object),
            noiNhan: expect.any(Object),
            ngayDen: expect.any(Object),
            ngayPhatHanh: expect.any(Object),
            hanXuLy: expect.any(Object),
            ngayTao: expect.any(Object),
            nguoiTao: expect.any(Object),
            nguoiPhuTrach: expect.any(Object),
            vanBanDenDuocTraLoi: expect.any(Object),
          }),
        );
      });
    });

    describe('getVanBan', () => {
      it('should return NewVanBan for default VanBan initial value', () => {
        const formGroup = service.createVanBanFormGroup(sampleWithNewData);

        const vanBan = service.getVanBan(formGroup);

        expect(vanBan).toMatchObject(sampleWithNewData);
      });

      it('should return NewVanBan for empty VanBan initial value', () => {
        const formGroup = service.createVanBanFormGroup();

        const vanBan = service.getVanBan(formGroup);

        expect(vanBan).toMatchObject({});
      });

      it('should return IVanBan', () => {
        const formGroup = service.createVanBanFormGroup(sampleWithRequiredData);

        const vanBan = service.getVanBan(formGroup);

        expect(vanBan).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IVanBan should not enable id FormControl', () => {
        const formGroup = service.createVanBanFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewVanBan should disable id FormControl', () => {
        const formGroup = service.createVanBanFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
