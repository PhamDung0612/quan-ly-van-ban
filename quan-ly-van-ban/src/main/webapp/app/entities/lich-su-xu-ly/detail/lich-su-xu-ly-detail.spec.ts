import { beforeEach, describe, expect, it, vi } from 'vitest';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';

import { FaIconLibrary } from '@fortawesome/angular-fontawesome';
import { faArrowLeft, faPencilAlt } from '@fortawesome/free-solid-svg-icons';
import { of } from 'rxjs';

import { LichSuXuLyDetail } from './lich-su-xu-ly-detail';

describe('LichSuXuLy Management Detail Component', () => {
  let comp: LichSuXuLyDetail;
  let fixture: ComponentFixture<LichSuXuLyDetail>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./lich-su-xu-ly-detail').then(m => m.LichSuXuLyDetail),
              resolve: { lichSuXuLy: () => of({ id: 2862 }) },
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
    fixture = TestBed.createComponent(LichSuXuLyDetail);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load lichSuXuLy on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', LichSuXuLyDetail);

      // THEN
      expect(instance.lichSuXuLy()).toEqual(expect.objectContaining({ id: 2862 }));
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
