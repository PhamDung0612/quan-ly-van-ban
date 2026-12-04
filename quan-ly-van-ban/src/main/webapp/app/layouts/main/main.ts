import { Component, OnInit, inject } from '@angular/core';
import { Router, RouterOutlet, TitleStrategy } from '@angular/router';

import Navbar from '../navbar/navbar';
import { AccountService } from 'app/core/auth';

@Component({
  selector: 'jhi-main',
  templateUrl: './main.html',
  imports: [RouterOutlet, Navbar],
})
export default class Main implements OnInit {
  private readonly router = inject(Router);
  private readonly titleStrategy = inject(TitleStrategy);
  private readonly accountService = inject(AccountService);

  ngOnInit(): void {
    // try to log in automatically
    this.accountService.identity().subscribe();
  }
}
