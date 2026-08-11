import { Route } from '@angular/router';

export function getRemoteRoutes(): Route[] {
  return [
    {
      path: '',
      loadComponent: () =>
        import('../pages/court-orders-grid/court-orders-grid.component').then(m => m.CourtOrdersGridComponent)
    }
  ];
}
