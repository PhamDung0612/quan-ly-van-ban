import { inject } from '@angular/core';
import { Router, Routes } from '@angular/router';

import { userRouteAccessService } from 'app/core/auth';
import { Authority } from 'app/shared/jhipster/constants';

import { documentGroups } from './entities/van-ban/document-folders';
import { errorRoute } from './layouts/error/error.route';

const routes: Routes = [
  {
    path: '',
    pathMatch: 'full',
    redirectTo: () => inject(Router).createUrlTree(['/van-ban'], { queryParams: documentGroups[0].items[0].queryParams }),
  },
  {
    path: 'admin',
    data: {
      authorities: [Authority.ADMIN],
    },
    canActivate: [userRouteAccessService],
    loadChildren: () => import('./admin/admin.routes'),
  },
  {
    path: 'account',
    loadChildren: () => import('./account/account.route'),
  },
  {
    path: 'login',
    loadComponent: () => import('./login/login'),
    title: 'Đăng nhập',
  },
  {
    path: '',
    loadChildren: () => import('./entities/entity.routes'),
  },
  ...errorRoute,
];

export default routes;
