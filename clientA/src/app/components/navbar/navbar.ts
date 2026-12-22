import { Component, inject, OnInit, signal } from '@angular/core';
import { Router } from '@angular/router';
import { RouterLink } from '@angular/router';
import { AccountService } from '../../services/account.service';

@Component({
  selector: 'app-navbar',
  imports: [RouterLink],
  templateUrl: './navbar.html',
  styleUrl: './navbar.css',
})
export class Navbar implements OnInit {
  ngOnInit(): void {
    this.accountService.currentUser$.subscribe((user) => this.signedIn.set(!!user));
  }
  accountService = inject(AccountService);
  signedIn = signal(false);
  private router = inject(Router);
  exit() {
    this.accountService.logout();
    this.router.navigateByUrl('login');
  }
}
