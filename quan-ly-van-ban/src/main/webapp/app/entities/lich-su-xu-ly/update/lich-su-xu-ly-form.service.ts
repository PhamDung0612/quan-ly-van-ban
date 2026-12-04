import { Service } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config';
import { ILichSuXuLy, NewLichSuXuLy } from '../lich-su-xu-ly.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ILichSuXuLy for edit and NewLichSuXuLyFormGroupInput for create.
 */
type LichSuXuLyFormGroupInput = ILichSuXuLy | PartialWithRequiredKeyOf<NewLichSuXuLy>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends ILichSuXuLy | NewLichSuXuLy> = Omit<T, 'thoiDiem'> & {
  thoiDiem?: string | null;
};

type LichSuXuLyFormRawValue = FormValueOf<ILichSuXuLy>;

type NewLichSuXuLyFormRawValue = FormValueOf<NewLichSuXuLy>;

type LichSuXuLyFormDefaults = Pick<NewLichSuXuLy, 'id' | 'thoiDiem'>;

type LichSuXuLyFormGroupContent = {
  id: FormControl<LichSuXuLyFormRawValue['id'] | NewLichSuXuLy['id']>;
  hanhDong: FormControl<LichSuXuLyFormRawValue['hanhDong']>;
  trangThaiTruoc: FormControl<LichSuXuLyFormRawValue['trangThaiTruoc']>;
  trangThaiSau: FormControl<LichSuXuLyFormRawValue['trangThaiSau']>;
  ghiChu: FormControl<LichSuXuLyFormRawValue['ghiChu']>;
  thoiDiem: FormControl<LichSuXuLyFormRawValue['thoiDiem']>;
  vanBan: FormControl<LichSuXuLyFormRawValue['vanBan']>;
  nguoiThucHien: FormControl<LichSuXuLyFormRawValue['nguoiThucHien']>;
};

export type LichSuXuLyFormGroup = FormGroup<LichSuXuLyFormGroupContent>;

@Service()
export class LichSuXuLyFormService {
  createLichSuXuLyFormGroup(lichSuXuLy?: LichSuXuLyFormGroupInput): LichSuXuLyFormGroup {
    const lichSuXuLyRawValue = this.convertLichSuXuLyToLichSuXuLyRawValue({
      ...this.getFormDefaults(),
      ...(lichSuXuLy ?? { id: null }),
    });

    return new FormGroup<LichSuXuLyFormGroupContent>({
      id: new FormControl(
        { value: lichSuXuLyRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      hanhDong: new FormControl(lichSuXuLyRawValue.hanhDong, {
        validators: [Validators.required],
      }),
      trangThaiTruoc: new FormControl(lichSuXuLyRawValue.trangThaiTruoc),
      trangThaiSau: new FormControl(lichSuXuLyRawValue.trangThaiSau, {
        validators: [Validators.required],
      }),
      ghiChu: new FormControl(lichSuXuLyRawValue.ghiChu, {
        validators: [Validators.maxLength(1000)],
      }),
      thoiDiem: new FormControl(lichSuXuLyRawValue.thoiDiem, {
        validators: [Validators.required],
      }),
      vanBan: new FormControl(lichSuXuLyRawValue.vanBan, {
        validators: [Validators.required],
      }),
      nguoiThucHien: new FormControl(lichSuXuLyRawValue.nguoiThucHien, {
        validators: [Validators.required],
      }),
    });
  }

  getLichSuXuLy(form: LichSuXuLyFormGroup): ILichSuXuLy | NewLichSuXuLy {
    return this.convertLichSuXuLyRawValueToLichSuXuLy(form.getRawValue());
  }

  resetForm(form: LichSuXuLyFormGroup, lichSuXuLy: LichSuXuLyFormGroupInput): void {
    const lichSuXuLyRawValue = this.convertLichSuXuLyToLichSuXuLyRawValue({ ...this.getFormDefaults(), ...lichSuXuLy });
    form.reset({
      ...lichSuXuLyRawValue,
      id: { value: lichSuXuLyRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): LichSuXuLyFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      thoiDiem: currentTime,
    };
  }

  private convertLichSuXuLyRawValueToLichSuXuLy(
    rawLichSuXuLy: LichSuXuLyFormRawValue | NewLichSuXuLyFormRawValue,
  ): ILichSuXuLy | NewLichSuXuLy {
    return {
      ...rawLichSuXuLy,
      thoiDiem: dayjs(rawLichSuXuLy.thoiDiem, DATE_TIME_FORMAT),
    };
  }

  private convertLichSuXuLyToLichSuXuLyRawValue(
    lichSuXuLy: ILichSuXuLy | (Partial<NewLichSuXuLy> & LichSuXuLyFormDefaults),
  ): LichSuXuLyFormRawValue | PartialWithRequiredKeyOf<NewLichSuXuLyFormRawValue> {
    return {
      ...lichSuXuLy,
      thoiDiem: lichSuXuLy.thoiDiem ? lichSuXuLy.thoiDiem.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
