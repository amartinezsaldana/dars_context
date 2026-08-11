import { Route } from '@angular/router';

export function getRemoteRoutes(): Route[] {
  return [
    {
      path: '',
      loadComponent: () =>
        import('../pages/safeguards-grid/safeguards-grid.component').then(m => m.SafeguardsGridComponent)
    }
  ];
}
