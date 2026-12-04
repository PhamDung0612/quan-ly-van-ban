import { Service } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { ITepDinhKem, NewTepDinhKem } from '../tep-dinh-kem.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ITepDinhKem for edit and NewTepDinhKemFormGroupInput for create.
 */
type TepDinhKemFormGroupInput = ITepDinhKem | PartialWithRequiredKeyOf<NewTepDinhKem>;

type TepDinhKemFormDefaults = Pick<NewTepDinhKem, 'id'>;

type TepDinhKemFormGroupContent = {
  id: FormControl<ITepDinhKem['id'] | NewTepDinhKem['id']>;
  tenTep: FormControl<ITepDinhKem['tenTep']>;
  duongDan: FormControl<ITepDinhKem['duongDan']>;
  vanBan: FormControl<ITepDinhKem['vanBan']>;
};

export type TepDinhKemFormGroup = FormGroup<TepDinhKemFormGroupContent>;

@Service()
export class TepDinhKemFormService {
  createTepDinhKemFormGroup(tepDinhKem?: TepDinhKemFormGroupInput): TepDinhKemFormGroup {
    const tepDinhKemRawValue = {
      ...this.getFormDefaults(),
      ...(tepDinhKem ?? { id: null }),
    };

    return new FormGroup<TepDinhKemFormGroupContent>({
      id: new FormControl(
        { value: tepDinhKemRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      tenTep: new FormControl(tepDinhKemRawValue.tenTep, {
        validators: [Validators.required, Validators.maxLength(255)],
      }),
      duongDan: new FormControl(tepDinhKemRawValue.duongDan, {
        validators: [Validators.required, Validators.maxLength(1000)],
      }),
      vanBan: new FormControl(tepDinhKemRawValue.vanBan, {
        validators: [Validators.required],
      }),
    });
  }

  getTepDinhKem(form: TepDinhKemFormGroup): ITepDinhKem | NewTepDinhKem {
    return form.getRawValue();
  }

  resetForm(form: TepDinhKemFormGroup, tepDinhKem: TepDinhKemFormGroupInput): void {
    const tepDinhKemRawValue = { ...this.getFormDefaults(), ...tepDinhKem };
    form.reset({
      ...tepDinhKemRawValue,
      id: { value: tepDinhKemRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): TepDinhKemFormDefaults {
    return {
      id: null,
    };
  }
}
