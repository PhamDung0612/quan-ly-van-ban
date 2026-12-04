import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../lich-su-xu-ly.test-samples';

import { LichSuXuLyFormService } from './lich-su-xu-ly-form.service';

describe('LichSuXuLy Form Service', () => {
  let service: LichSuXuLyFormService;

  beforeEach(() => {
    service = TestBed.inject(LichSuXuLyFormService);
  });

  describe('Service methods', () => {
    describe('createLichSuXuLyFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createLichSuXuLyFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            hanhDong: expect.any(Object),
            trangThaiTruoc: expect.any(Object),
            trangThaiSau: expect.any(Object),
            ghiChu: expect.any(Object),
            thoiDiem: expect.any(Object),
            vanBan: expect.any(Object),
            nguoiThucHien: expect.any(Object),
          }),
        );
      });

      it('passing ILichSuXuLy should create a new form with FormGroup', () => {
        const formGroup = service.createLichSuXuLyFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            hanhDong: expect.any(Object),
            trangThaiTruoc: expect.any(Object),
            trangThaiSau: expect.any(Object),
            ghiChu: expect.any(Object),
            thoiDiem: expect.any(Object),
            vanBan: expect.any(Object),
            nguoiThucHien: expect.any(Object),
          }),
        );
      });
    });

    describe('getLichSuXuLy', () => {
      it('should return NewLichSuXuLy for default LichSuXuLy initial value', () => {
        const formGroup = service.createLichSuXuLyFormGroup(sampleWithNewData);

        const lichSuXuLy = service.getLichSuXuLy(formGroup);

        expect(lichSuXuLy).toMatchObject(sampleWithNewData);
      });

      it('should return NewLichSuXuLy for empty LichSuXuLy initial value', () => {
        const formGroup = service.createLichSuXuLyFormGroup();

        const lichSuXuLy = service.getLichSuXuLy(formGroup);

        expect(lichSuXuLy).toMatchObject({});
      });

      it('should return ILichSuXuLy', () => {
        const formGroup = service.createLichSuXuLyFormGroup(sampleWithRequiredData);

        const lichSuXuLy = service.getLichSuXuLy(formGroup);

        expect(lichSuXuLy).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing ILichSuXuLy should not enable id FormControl', () => {
        const formGroup = service.createLichSuXuLyFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewLichSuXuLy should disable id FormControl', () => {
        const formGroup = service.createLichSuXuLyFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
