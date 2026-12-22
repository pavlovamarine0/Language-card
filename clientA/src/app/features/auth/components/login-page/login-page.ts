import { CommonModule } from '@angular/common';
import { Component, inject, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { UserService } from '../../../../services/user.service';
import { UserModel } from '../../../../Models/user.model';
import { Router } from '@angular/router';
import { AccountService } from '../../../../services/account.service';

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
  accountService = inject(AccountService);
  ngOnInit(): void {
    this.accountService.currentUser$.subscribe(user => {
      if(user){
        this.router.navigateByUrl('thema');
      }
    })
  }
  login() {
    this.accountService.login(this.userLogin).subscribe((u) => {
      this.router.navigateByUrl('thema');
    });
  }
}
