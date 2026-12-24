import { inject, Service } from '@angular/core';
import { AccountApiService } from '../api/account.api.service';
import { BehaviorSubject, tap } from 'rxjs';
import { UserModel } from '../../../Models/user.model';

@Service()
export class AccountStoreService {
  private api = inject(AccountApiService);
  private currentUserSource = new BehaviorSubject<AuthUserModel | null>(null);
  currentUser$ = this.currentUserSource.asObservable();
  logout() {
    this.currentUserSource.next(null);
    localStorage.removeItem('token');
  }
  login(user: UserModel) {
    return this.api.login(user).pipe(
      tap((response) => {
        if (response) {
          const authUser = new AuthUserModel();
          authUser.email = user.email;
          authUser.token = response.token;
          this.currentUserSource.next(authUser);
          localStorage.setItem('token', response.token);
        }
      }),
    );
  }
}
class AuthUserModel {
  email = '';
  token = '';
  username = '';
}
