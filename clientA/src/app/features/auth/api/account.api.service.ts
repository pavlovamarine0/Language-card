import { inject, Service } from '@angular/core';
import { environment } from '../../../../environment/environment';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, tap } from 'rxjs';
import { UserModel } from '../../../Models/user.model';
import { LoginResponseModel } from '../models/login-response-model';

@Service()
export class AccountApiService {
    private readonly url = environment.apiUrl + 'users';
  private readonly _client = inject(HttpClient);
  login(user: UserModel) {
    return this._client
      .post<LoginResponseModel>(this.url + '/login', user)
  }
}
