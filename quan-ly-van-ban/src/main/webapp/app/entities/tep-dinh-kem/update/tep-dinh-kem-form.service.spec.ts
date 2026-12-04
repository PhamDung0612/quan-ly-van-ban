import { beforeEach, describe, expect, it } from 'vitest';
import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../tep-dinh-kem.test-samples';

import { TepDinhKemFormService } from './tep-dinh-kem-form.service';

describe('TepDinhKem Form Service', () => {
  let service: TepDinhKemFormService;

  beforeEach(() => {
    service = TestBed.inject(TepDinhKemFormService);
  });

  describe('Service methods', () => {
    describe('createTepDinhKemFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createTepDinhKemFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            tenTep: expect.any(Object),
            duongDan: expect.any(Object),
            vanBan: expect.any(Object),
          }),
        );
      });

      it('passing ITepDinhKem should create a new form with FormGroup', () => {
        const formGroup = service.createTepDinhKemFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            tenTep: expect.any(Object),
            duongDan: expect.any(Object),
            vanBan: expect.any(Object),
          }),
        );
      });
    });

    describe('getTepDinhKem', () => {
      it('should return NewTepDinhKem for default TepDinhKem initial value', () => {
        const formGroup = service.createTepDinhKemFormGroup(sampleWithNewData);

        const tepDinhKem = service.getTepDinhKem(formGroup);

        expect(tepDinhKem).toMatchObject(sampleWithNewData);
      });

      it('should return NewTepDinhKem for empty TepDinhKem initial value', () => {
        const formGroup = service.createTepDinhKemFormGroup();

        const tepDinhKem = service.getTepDinhKem(formGroup);

        expect(tepDinhKem).toMatchObject({});
      });

      it('should return ITepDinhKem', () => {
        const formGroup = service.createTepDinhKemFormGroup(sampleWithRequiredData);

        const tepDinhKem = service.getTepDinhKem(formGroup);

        expect(tepDinhKem).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing ITepDinhKem should not enable id FormControl', () => {
        const formGroup = service.createTepDinhKemFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewTepDinhKem should disable id FormControl', () => {
        const formGroup = service.createTepDinhKemFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
