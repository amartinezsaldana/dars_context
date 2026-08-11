import { Route } from '@angular/router';

export function getRemoteRoutes(): Route[] {
  return [
    {
      path: '',
      loadComponent: () =>
        import('../pages/interventions-grid/interventions-grid.component').then(m => m.InterventionsGridComponent)
    }
  ];
}
