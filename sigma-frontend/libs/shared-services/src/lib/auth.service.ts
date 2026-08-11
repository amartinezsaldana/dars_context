import { Injectable } from '@angular/core';
import { Router } from '@angular/router';

@Injectable({ providedIn: 'root' })
export class AuthService {
  constructor(private router: Router) {}

  login(token: string) {
    localStorage.setItem('auth_token', token);
  }

  logout() {
    localStorage.removeItem('auth_token');
    this.router.navigateByUrl('/mfe-login'); // 👈 redirige al login
  }

  isAuthenticated(): boolean {
    return !!localStorage.getItem('auth_token');
  }
}
