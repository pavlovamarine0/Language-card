import { CommonModule } from '@angular/common';
import { Component, inject, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { UserService } from '../../../../services/user.service';
import { UserModel } from '../../../../Models/user.model';
import { Router } from '@angular/router';
import { AccountStoreService } from '../../store/account.store.service';

@Component({
  selector: 'app-login-page',
  imports: [CommonModule, FormsModule],
  templateUrl: './login-page.html',
  styleUrl: './login-page.css',
})
export class LoginPage implements OnInit {
  userLogin = new UserModel();
  userService = inject(UserService);
  router = inject(Router);
  accountStoreService = inject(AccountStoreService);
  ngOnInit(): void {
    this.accountStoreService.currentUser$.subscribe(user => {
      if(user){
        this.router.navigateByUrl('thema');
      }
    })
  }
  login() {
    this.accountStoreService.login(this.userLogin).subscribe((u) => {
      this.router.navigateByUrl('thema');
    });
  }
}
