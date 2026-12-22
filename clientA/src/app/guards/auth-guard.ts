import { inject } from '@angular/core';
import { CanActivateFn } from '@angular/router';
import { AccountService } from '../services/account.service';
import { map } from 'rxjs';

export const authGuard: CanActivateFn = (route, state) => {
  const accountServoce = inject(AccountService);
  return accountServoce.currentUser$.pipe(map(user => !!user));
};
