import { Route } from '@angular/router';

export function getRemoteRoutes(): Route[] {
  return [
    {
      path: '',
      loadComponent: () =>
        import('../pages/police-reports-grid/police-reports-grid.component').then(m => m.PoliceReportsGridComponent)
    }
  ];
}
