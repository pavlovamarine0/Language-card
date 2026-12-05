import { HttpClient } from '@angular/common/http';
import { inject, Service } from '@angular/core';
import { UserModel } from '../Models/user.model';
import { environment } from '../../environment/environment';
import { LoginResponseModel } from '../Models/login-response-model';
@Service()
export class UserService {
  private readonly url = environment.apiUrl + 'users';
  private readonly _client = inject(HttpClient);

  getAll() {
    return this._client.get<UserModel[]>(this.url);
  }
  create(user: UserModel) {
    return this._client.post<UserModel>(this.url + '/register', {
      username: user.username,
      email: user.email,
      password: user.password,
    });
  }
  login(user: UserModel) {
    return this._client.post<LoginResponseModel>(this.url + '/login', {
      email: user.email,
      password: user.password,
    });
  }
  getMe() {
    return this._client.get<UserModel>(`${this.url}/me`, {
      headers: {
        Authorization: JSON.parse(localStorage.getItem('user')!).userId
      },
    });
  }
  update(user: UserModel) {
    return this._client.put<UserModel>(this.url, {
      userName: user.username,
      email: user.email,
      password: user.password,
    });
  }
  delete(id: number) {
    return this._client.delete<void>(`${this.url}/${id}`);
  }
}
