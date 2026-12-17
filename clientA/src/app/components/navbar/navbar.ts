import { Component, inject, signal } from '@angular/core';
import { Router } from '@angular/router';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-navbar',
  imports: [RouterLink],
  templateUrl: './navbar.html',
  styleUrl: './navbar.css',
})
export class Navbar {
  signedIn = signal(!!localStorage.getItem);
  private router = inject(Router);
   exit(){
    this.signedIn.set(false);
    localStorage.removeItem('token');
    this.router.navigateByUrl('login');
  }
}
