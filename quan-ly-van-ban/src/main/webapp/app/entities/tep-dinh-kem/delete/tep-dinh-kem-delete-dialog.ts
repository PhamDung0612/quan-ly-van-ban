import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap/modal';

import { ITEM_DELETED_EVENT } from 'app/config';
import { AlertError } from 'app/shared/alert';
import { TepDinhKemService } from '../service/tep-dinh-kem.service';
import { ITepDinhKem } from '../tep-dinh-kem.model';

@Component({
  templateUrl: './tep-dinh-kem-delete-dialog.html',
  imports: [FormsModule, FontAwesomeModule, AlertError],
})
export class TepDinhKemDeleteDialog {
  tepDinhKem?: ITepDinhKem;

  protected readonly tepDinhKemService = inject(TepDinhKemService);
  protected readonly activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.tepDinhKemService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
