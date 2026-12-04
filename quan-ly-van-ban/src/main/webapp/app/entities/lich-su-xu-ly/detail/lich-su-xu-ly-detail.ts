import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';

import { Alert, AlertError } from 'app/shared/alert';
import { FormatMediumDatetimePipe } from 'app/shared/date';
import { ILichSuXuLy } from '../lich-su-xu-ly.model';

@Component({
  selector: 'jhi-lich-su-xu-ly-detail',
  templateUrl: './lich-su-xu-ly-detail.html',
  imports: [FontAwesomeModule, Alert, AlertError, RouterLink, FormatMediumDatetimePipe],
})
export class LichSuXuLyDetail {
  readonly lichSuXuLy = input<ILichSuXuLy | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}
