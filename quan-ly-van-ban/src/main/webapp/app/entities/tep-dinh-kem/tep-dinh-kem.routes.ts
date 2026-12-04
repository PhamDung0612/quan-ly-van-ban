import { Routes } from '@angular/router';

import { ASC } from 'app/config';
import { userRouteAccessService } from 'app/core/auth';

import TepDinhKemResolve from './route/tep-dinh-kem-routing-resolve.service';

const tepDinhKemRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/tep-dinh-kem').then(m => m.TepDinhKem),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/tep-dinh-kem-detail').then(m => m.TepDinhKemDetail),
    resolve: {
      tepDinhKem: TepDinhKemResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/tep-dinh-kem-update').then(m => m.TepDinhKemUpdate),
    resolve: {
      tepDinhKem: TepDinhKemResolve,
    },
    canActivate: [userRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/tep-dinh-kem-update').then(m => m.TepDinhKemUpdate),
    resolve: {
      tepDinhKem: TepDinhKemResolve,
    },
    canActivate: [userRouteAccessService],
  },
];

export default tepDinhKemRoute;
