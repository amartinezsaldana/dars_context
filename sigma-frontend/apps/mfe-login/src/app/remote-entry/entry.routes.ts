import { Route } from '@angular/router';

export function getRemoteRoutes(): Route[] {
  return [
    {
      path: '',
      loadComponent: () =>
        import('../login/login.component').then(m => m.LoginComponent)
    }
  ];
}
