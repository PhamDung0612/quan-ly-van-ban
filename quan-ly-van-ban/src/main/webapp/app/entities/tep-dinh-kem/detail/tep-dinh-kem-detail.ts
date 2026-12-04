import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';

import { Alert, AlertError } from 'app/shared/alert';
import { ITepDinhKem } from '../tep-dinh-kem.model';

@Component({
  selector: 'jhi-tep-dinh-kem-detail',
  templateUrl: './tep-dinh-kem-detail.html',
  imports: [FontAwesomeModule, Alert, AlertError, RouterLink],
})
export class TepDinhKemDetail {
  readonly tepDinhKem = input<ITepDinhKem | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}
