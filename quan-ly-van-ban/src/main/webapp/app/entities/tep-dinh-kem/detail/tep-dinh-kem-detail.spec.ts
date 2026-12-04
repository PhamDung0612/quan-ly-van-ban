import { beforeEach, describe, expect, it, vi } from 'vitest';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';

import { FaIconLibrary } from '@fortawesome/angular-fontawesome';
import { faArrowLeft, faPencilAlt } from '@fortawesome/free-solid-svg-icons';
import { of } from 'rxjs';

import { TepDinhKemDetail } from './tep-dinh-kem-detail';

describe('TepDinhKem Management Detail Component', () => {
  let comp: TepDinhKemDetail;
  let fixture: ComponentFixture<TepDinhKemDetail>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./tep-dinh-kem-detail').then(m => m.TepDinhKemDetail),
              resolve: { tepDinhKem: () => of({ id: 4448 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    });
    const library = TestBed.inject(FaIconLibrary);
    library.addIcons(faArrowLeft);
    library.addIcons(faPencilAlt);
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(TepDinhKemDetail);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load tepDinhKem on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', TepDinhKemDetail);

      // THEN
      expect(instance.tepDinhKem()).toEqual(expect.objectContaining({ id: 4448 }));
    });
  });

  describe('PreviousState', () => {
    it('should navigate to previous state', () => {
      vi.spyOn(globalThis.history, 'back');
      comp.previousState();
      expect(globalThis.history.back).toHaveBeenCalled();
    });
  });
});
