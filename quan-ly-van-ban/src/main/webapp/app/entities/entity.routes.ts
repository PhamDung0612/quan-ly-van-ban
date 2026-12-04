import { Routes } from '@angular/router';

const routes: Routes = [
  {
    path: 'user-management',
    title: 'UserManagements',
    loadChildren: () => import('./admin/user-management/user-management.routes'),
  },
  {
    path: 'authority',
    title: 'Authorities',
    loadChildren: () => import('./admin/authority/authority.routes'),
  },
  {
    path: 'van-ban',
    title: 'VanBans',
    loadChildren: () => import('./van-ban/van-ban.routes'),
  },
  {
    path: 'lich-su-xu-ly',
    title: 'LichSuXuLies',
    loadChildren: () => import('./lich-su-xu-ly/lich-su-xu-ly.routes'),
  },
  {
    path: 'tep-dinh-kem',
    title: 'TepDinhKems',
    loadChildren: () => import('./tep-dinh-kem/tep-dinh-kem.routes'),
  },
  // jhipster-needle-add-entity-route - JHipster will add entity modules routes here
];

export default routes;
