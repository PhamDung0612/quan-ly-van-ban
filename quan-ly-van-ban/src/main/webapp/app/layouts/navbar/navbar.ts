import { httpResource } from '@angular/common/http';
import { Component, OnInit, computed, inject, signal } from '@angular/core';
import { Router, RouterLink } from '@angular/router';
import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { faLandmark, faChevronDown, faPaperclip, faClockRotateLeft, faBars, faXmark } from '@fortawesome/free-solid-svg-icons';
import { NgbDropdown, NgbDropdownMenu, NgbDropdownToggle } from '@ng-bootstrap/ng-bootstrap/dropdown';
import { serverApiUrl } from 'app/config';
import { AccountService } from 'app/core/auth';
import { currentFolder, documentGroups } from 'app/entities/van-ban/document-folders';
import { ProfileService } from 'app/layouts/profiles/profile.service';
import { LoginService } from 'app/login/login.service';

@Component({
  selector: 'jhi-navbar',
  templateUrl: './navbar.html',
  styleUrl: './navbar.scss',
  imports: [RouterLink, FontAwesomeModule, NgbDropdown, NgbDropdownMenu, NgbDropdownToggle],
})
export default class Navbar implements OnInit {
  readonly account = inject(AccountService).account;
  readonly documentMenus = documentGroups;
  readonly icons = { faLandmark, faChevronDown, faPaperclip, faClockRotateLeft, faBars, faXmark };
  readonly drawerOpen = signal(false);
  readonly folded = signal<Record<string, boolean>>({});
  private readonly router = inject(Router);
  private readonly loginService = inject(LoginService);
  private readonly profiles = inject(ProfileService);
  readonly active = computed(() => {
    const url = this.router.lastSuccessfulNavigation()?.finalUrl;
    return url?.root.children['primary']?.segments.map(s => s.path).join('/') === 'van-ban'
      ? currentFolder(url.queryParamMap)?.item
      : undefined;
  });
  readonly counts = documentGroups.map(group =>
    httpResource<number>(() => {
      this.router.lastSuccessfulNavigation();
      return this.account() ? { url: serverApiUrl + 'api/van-bans/count', params: { 'loai.equals': group.type } } : undefined;
    }),
  );
  readonly displayName = computed(() => {
    const user = this.account();
    return [user?.firstName, user?.lastName].filter(Boolean).join(' ') || user?.login || '';
  });

  ngOnInit(): void {
    this.profiles.getProfileInfo().subscribe();
  }
  toggleGroup(type: string): void {
    this.folded.update(groups => ({ ...groups, [type]: !groups[type] }));
  }
  collapseNavbar(): void {
    this.drawerOpen.set(false);
  }
  logout(): void {
    this.collapseNavbar();
    this.loginService.logout();
    this.router.navigate(['/login']);
  }
}
