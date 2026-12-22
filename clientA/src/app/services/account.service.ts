import { inject, Service } from '@angular/core';
import { BehaviorSubject, tap } from 'rxjs';
import { UserModel } from '../Models/user.model';
import { LoginResponseModel } from '../features/auth/models/login-response-model';
import { environment } from '../../environment/environment';
import { HttpClient } from '@angular/common/http';

@Service()
export class AccountService {
  private readonly url = environment.apiUrl + 'users';
  private readonly _client = inject(HttpClient);
  private token = localStorage.getItem('token');
  private currentUserSource = new BehaviorSubject<AuthUserModel | null>(null);
  currentUser$ = this.currentUserSource.asObservable();
  logout() {
    this.currentUserSource.next(null);
    localStorage.removeItem('token');
  }
  login(user: UserModel) {
    return this._client
      .post<LoginResponseModel>(this.url + '/login', {
        email: user.email,
        password: user.password,
      })
      .pipe(
        tap((response) => {
          if (response) {
            const authUser = new AuthUserModel();
            ((authUser.email = user.email), (authUser.token = response.token));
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
