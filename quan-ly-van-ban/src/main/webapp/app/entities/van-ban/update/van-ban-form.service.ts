import { Service } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config';
import { IVanBan, NewVanBan } from '../van-ban.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IVanBan for edit and NewVanBanFormGroupInput for create.
 */
type VanBanFormGroupInput = IVanBan | PartialWithRequiredKeyOf<NewVanBan>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IVanBan | NewVanBan> = Omit<T, 'ngayTao'> & {
  ngayTao?: string | null;
};

type VanBanFormRawValue = FormValueOf<IVanBan>;

type NewVanBanFormRawValue = FormValueOf<NewVanBan>;

type VanBanFormDefaults = Pick<NewVanBan, 'id' | 'ngayTao'>;

type VanBanFormGroupContent = {
  id: FormControl<VanBanFormRawValue['id'] | NewVanBan['id']>;
  trichYeu: FormControl<VanBanFormRawValue['trichYeu']>;
  soKyHieu: FormControl<VanBanFormRawValue['soKyHieu']>;
  soVaoSo: FormControl<VanBanFormRawValue['soVaoSo']>;
  soDi: FormControl<VanBanFormRawValue['soDi']>;
  loai: FormControl<VanBanFormRawValue['loai']>;
  trangThai: FormControl<VanBanFormRawValue['trangThai']>;
  coQuanGui: FormControl<VanBanFormRawValue['coQuanGui']>;
  noiNhan: FormControl<VanBanFormRawValue['noiNhan']>;
  ngayDen: FormControl<VanBanFormRawValue['ngayDen']>;
  ngayPhatHanh: FormControl<VanBanFormRawValue['ngayPhatHanh']>;
  hanXuLy: FormControl<VanBanFormRawValue['hanXuLy']>;
  ngayTao: FormControl<VanBanFormRawValue['ngayTao']>;
  nguoiTao: FormControl<VanBanFormRawValue['nguoiTao']>;
  nguoiPhuTrach: FormControl<VanBanFormRawValue['nguoiPhuTrach']>;
  vanBanDenDuocTraLoi: FormControl<VanBanFormRawValue['vanBanDenDuocTraLoi']>;
};

export type VanBanFormGroup = FormGroup<VanBanFormGroupContent>;

@Service()
export class VanBanFormService {
  createVanBanFormGroup(vanBan?: VanBanFormGroupInput): VanBanFormGroup {
    const vanBanRawValue = this.convertVanBanToVanBanRawValue({
      ...this.getFormDefaults(),
      ...(vanBan ?? { id: null }),
    });

    return new FormGroup<VanBanFormGroupContent>({
      id: new FormControl(
        { value: vanBanRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      trichYeu: new FormControl(vanBanRawValue.trichYeu, {
        validators: [Validators.required, Validators.maxLength(500)],
      }),
      soKyHieu: new FormControl(vanBanRawValue.soKyHieu, {
        validators: [Validators.maxLength(50)],
      }),
      soVaoSo: new FormControl(vanBanRawValue.soVaoSo, {
        validators: [Validators.min(1)],
      }),
      soDi: new FormControl(vanBanRawValue.soDi, {
        validators: [Validators.min(1)],
      }),
      loai: new FormControl(vanBanRawValue.loai, {
        validators: [Validators.required],
      }),
      trangThai: new FormControl(vanBanRawValue.trangThai, {
        validators: [Validators.required],
      }),
      coQuanGui: new FormControl(vanBanRawValue.coQuanGui, {
        validators: [Validators.maxLength(255)],
      }),
      noiNhan: new FormControl(vanBanRawValue.noiNhan, {
        validators: [Validators.maxLength(500)],
      }),
      ngayDen: new FormControl(vanBanRawValue.ngayDen),
      ngayPhatHanh: new FormControl(vanBanRawValue.ngayPhatHanh),
      hanXuLy: new FormControl(vanBanRawValue.hanXuLy),
      ngayTao: new FormControl(vanBanRawValue.ngayTao, {
        validators: [Validators.required],
      }),
      nguoiTao: new FormControl(vanBanRawValue.nguoiTao, {
        validators: [Validators.required],
      }),
      nguoiPhuTrach: new FormControl(vanBanRawValue.nguoiPhuTrach),
      vanBanDenDuocTraLoi: new FormControl(vanBanRawValue.vanBanDenDuocTraLoi),
    });
  }

  getVanBan(form: VanBanFormGroup): IVanBan | NewVanBan {
    return this.convertVanBanRawValueToVanBan(form.getRawValue());
  }

  resetForm(form: VanBanFormGroup, vanBan: VanBanFormGroupInput): void {
    const vanBanRawValue = this.convertVanBanToVanBanRawValue({ ...this.getFormDefaults(), ...vanBan });
    form.reset({
      ...vanBanRawValue,
      id: { value: vanBanRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): VanBanFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      ngayTao: currentTime,
    };
  }

  private convertVanBanRawValueToVanBan(rawVanBan: VanBanFormRawValue | NewVanBanFormRawValue): IVanBan | NewVanBan {
    return {
      ...rawVanBan,
      ngayTao: dayjs(rawVanBan.ngayTao, DATE_TIME_FORMAT),
    };
  }

  private convertVanBanToVanBanRawValue(
    vanBan: IVanBan | (Partial<NewVanBan> & VanBanFormDefaults),
  ): VanBanFormRawValue | PartialWithRequiredKeyOf<NewVanBanFormRawValue> {
    return {
      ...vanBan,
      ngayTao: vanBan.ngayTao ? vanBan.ngayTao.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
