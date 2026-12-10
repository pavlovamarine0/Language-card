import { HttpClient } from '@angular/common/http';
import { inject, Service } from '@angular/core';
import { ThemaModel } from '../Models/thema.model';
import { environment } from '../../environment/environment';

@Service()
export class ThemaService {
  private readonly url = environment.apiUrl + 'themas';
  private readonly _client = inject(HttpClient);
  getAll() {
    return this._client.get<ThemaModel[]>(this.url);
  }
  getAllThemes() {
    return this._client.get<ThemaModel[]>(this.url,
      {
      headers: {
        Authorization: "Bearer " + localStorage.getItem('token')!
      },
    }
    );
  }

  create(thema: ThemaModel) {
    return this._client.post<ThemaModel>(this.url, {name: thema.name},
        {
      headers: {
        Authorization: "Bearer " + localStorage.getItem('token')!
      },
    }
    );
  }
  delete(id: number) {
    return this._client.delete<void>(`${this.url}/${id}`);
  }
  update(thema: ThemaModel) {
    return this._client.put<ThemaModel>(this.url, thema);
  }
}
