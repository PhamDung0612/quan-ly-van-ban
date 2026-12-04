import { Routes } from '@angular/router';

import { ASC } from 'app/config';
import { userRouteAccessService } from 'app/core/auth';

import VanBanResolve from './route/van-ban-routing-resolve.service';

const vanBanRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/van-ban').then(m => m.VanBan),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/van-ban-detail').then(m => m.VanBanDetail),
    resolve: {
      vanBan: VanBanResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/van-ban-update').then(m => m.VanBanUpdate),
    resolve: {
      vanBan: VanBanResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/van-ban-update').then(m => m.VanBanUpdate),
    resolve: {
      vanBan: VanBanResolve,
    },
    canActivate: [userRouteAccessService],
  },
];

export default vanBanRoute;
