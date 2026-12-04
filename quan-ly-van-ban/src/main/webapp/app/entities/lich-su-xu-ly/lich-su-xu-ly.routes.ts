import { Routes } from '@angular/router';

import { ASC } from 'app/config';
import { userRouteAccessService } from 'app/core/auth';

import LichSuXuLyResolve from './route/lich-su-xu-ly-routing-resolve.service';

const lichSuXuLyRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/lich-su-xu-ly').then(m => m.LichSuXuLy),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/lich-su-xu-ly-detail').then(m => m.LichSuXuLyDetail),
    resolve: {
      lichSuXuLy: LichSuXuLyResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/lich-su-xu-ly-update').then(m => m.LichSuXuLyUpdate),
    resolve: {
      lichSuXuLy: LichSuXuLyResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/lich-su-xu-ly-update').then(m => m.LichSuXuLyUpdate),
    resolve: {
      lichSuXuLy: LichSuXuLyResolve,
    },
    canActivate: [userRouteAccessService],
  },
];

export default lichSuXuLyRoute;
