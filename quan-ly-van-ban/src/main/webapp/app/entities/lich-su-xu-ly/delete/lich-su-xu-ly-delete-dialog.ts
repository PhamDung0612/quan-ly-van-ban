import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap/modal';

import { ITEM_DELETED_EVENT } from 'app/config';
import { AlertError } from 'app/shared/alert';
import { ILichSuXuLy } from '../lich-su-xu-ly.model';
import { LichSuXuLyService } from '../service/lich-su-xu-ly.service';

@Component({
  templateUrl: './lich-su-xu-ly-delete-dialog.html',
  imports: [FormsModule, FontAwesomeModule, AlertError],
})
export class LichSuXuLyDeleteDialog {
  lichSuXuLy?: ILichSuXuLy;

  protected readonly lichSuXuLyService = inject(LichSuXuLyService);
  protected readonly activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.lichSuXuLyService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
