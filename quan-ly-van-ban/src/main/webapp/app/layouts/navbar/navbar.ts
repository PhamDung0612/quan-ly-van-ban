import { Component, OnInit, inject, signal } from '@angular/core';
import { Router, RouterLink, RouterLinkActive } from '@angular/router';

import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { NgbCollapse } from '@ng-bootstrap/ng-bootstrap/collapse';
import { NgbDropdown, NgbDropdownMenu, NgbDropdownToggle } from '@ng-bootstrap/ng-bootstrap/dropdown';
import { environment } from 'environments/environment';

import { AccountService } from 'app/core/auth';
import { ProfileService } from 'app/layouts/profiles/profile.service';
import { LoaiVanBan } from 'app/entities/enumerations/loai-van-ban.model';
import { TrangThaiVanBan } from 'app/entities/enumerations/trang-thai-van-ban.model';
import { LoginService } from 'app/login/login.service';
import { HasAnyAuthorityDirective } from 'app/shared/auth';

@Component({
  selector: 'jhi-navbar',
  templateUrl: './navbar.html',
  styleUrl: './navbar.scss',
  imports: [
    RouterLink,
    RouterLinkActive,
    FontAwesomeModule,
    NgbCollapse,
    NgbDropdown,
    NgbDropdownMenu,
    NgbDropdownToggle,
    HasAnyAuthorityDirective,
  ],
})
export default class Navbar implements OnInit {
  readonly inProduction = signal(true);
  readonly isNavbarCollapsed = signal(true);
  readonly openAPIEnabled = signal(false);
  readonly version: string;
  readonly account = inject(AccountService).account;

  readonly documentMenus = [
    {
      id: 'van-ban-den',
      label: 'Văn bản đến',
      items: [
        this.documentItem('Cần vào sổ', LoaiVanBan.DEN, TrangThaiVanBan.CHO_VAO_SO),
        this.documentItem('Chờ xử lý', LoaiVanBan.DEN, TrangThaiVanBan.CHO_XU_LY),
        this.documentItem('Đã xử lý', LoaiVanBan.DEN, TrangThaiVanBan.DA_XU_LY),
        this.documentItem('Dự thảo trả lời', LoaiVanBan.DI, TrangThaiVanBan.DU_THAO, true),
        this.documentItem('Chờ lãnh đạo phê duyệt', LoaiVanBan.DEN, TrangThaiVanBan.CHO_LANH_DAO_PHE_DUYET),
      ],
    },
    {
      id: 'van-ban-di',
      label: 'Văn bản đi',
      items: [
        this.documentItem('Chờ xử lý', LoaiVanBan.DI, TrangThaiVanBan.CHO_XU_LY),
        this.documentItem('Chờ cấp số', LoaiVanBan.DI, TrangThaiVanBan.CHO_CAP_SO),
        this.documentItem('Đã phát hành', LoaiVanBan.DI, TrangThaiVanBan.DA_PHAT_HANH),
        this.documentItem('Dự thảo', LoaiVanBan.DI, TrangThaiVanBan.DU_THAO),
        this.documentItem('Chờ lãnh đạo phê duyệt', LoaiVanBan.DI, TrangThaiVanBan.CHO_LANH_DAO_PHE_DUYET),
      ],
    },
  ];

  private readonly loginService = inject(LoginService);
  private readonly profileService = inject(ProfileService);
  private readonly router = inject(Router);

  constructor() {
    const { VERSION } = environment;
    if (VERSION) {
      this.version = VERSION.toLowerCase().startsWith('v') ? VERSION : `v${VERSION}`;
    } else {
      this.version = '';
    }
  }

  ngOnInit(): void {
    this.profileService.getProfileInfo().subscribe(profileInfo => {
      this.inProduction.set(profileInfo.inProduction ?? true);
      this.openAPIEnabled.set(profileInfo.openAPIEnabled ?? false);
    });
  }

  collapseNavbar(): void {
    this.isNavbarCollapsed.set(true);
  }

  login(): void {
    this.router.navigate(['/login']);
  }

  logout(): void {
    this.collapseNavbar();
    this.loginService.logout();
    this.router.navigate(['']);
  }

  private documentItem(label: string, loai: LoaiVanBan, trangThai: TrangThaiVanBan, linkedReply = false) {
    return {
      label,
      queryParams: {
        'filter[loai.equals]': loai,
        'filter[trangThai.equals]': trangThai,
        ...(linkedReply ? { 'filter[vanBanDenDuocTraLoiId.specified]': 'true' } : {}),
      },
    };
  }
}
