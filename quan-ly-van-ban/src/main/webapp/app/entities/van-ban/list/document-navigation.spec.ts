import { provideHttpClient, HttpResponse, withInterceptors } from '@angular/common/http';
import { signal } from '@angular/core';
import { TestBed } from '@angular/core/testing';
import { provideRouter, Router } from '@angular/router';
import { FaIconLibrary } from '@fortawesome/angular-fontawesome';
import { of } from 'rxjs';
import { expect, it } from 'vitest';

import routes from 'app/app.routes';
import { fontAwesomeIcons } from 'app/config/font-awesome-icons';
import { AccountService } from 'app/core/auth';
import Main from 'app/layouts/main/main';
import { ProfileService } from 'app/layouts/profiles/profile.service';
import { documentGroups } from '../document-folders';

it('opens the register from home and keeps each folder active while searching', async () => {
  const account = signal({ login: 'demo', authorities: ['ROLE_ADMIN'] });
  TestBed.configureTestingModule({
    providers: [
      provideRouter(routes),
      provideHttpClient(
        withInterceptors([
          request =>
            of(
              new HttpResponse({
                body: request.url.endsWith('/count') ? 0 : [],
                status: 200,
              }),
            ),
        ]),
      ),
      { provide: AccountService, useValue: { account, identity: () => of(account()) } },
      { provide: ProfileService, useValue: { getProfileInfo: () => of({}) } },
    ],
  });
  TestBed.inject(FaIconLibrary).addIcons(...fontAwesomeIcons);
  const router = TestBed.inject(Router);
  const fixture = TestBed.createComponent(Main);
  fixture.detectChanges();
  await router.navigateByUrl('/');
  fixture.detectChanges();
  await Promise.resolve();
  fixture.detectChanges();
  const ui: HTMLElement = fixture.nativeElement;
  expect(ui.querySelector('h1')?.textContent).toBe('VB cần vào sổ');
  expect(ui.querySelectorAll('a.folder')).toHaveLength(10);
  for (const group of documentGroups) {
    for (const folder of group.items) {
      await router.navigate(['/van-ban'], { queryParams: { ...folder.queryParams, 'filter[keyword.contains]': 'test', page: 2 } });
      fixture.detectChanges();
      await Promise.resolve();
      fixture.detectChanges();
      expect(ui.querySelector('a[aria-current="page"]')?.textContent?.trim()).toBe(folder.label);
      expect(ui.querySelector('h1')?.textContent).toBe(folder.label);
      expect(ui.querySelector<HTMLInputElement>('input[name=keyword]')?.value).toBe('test');
    }
  }
}, 20000);
