import { Route } from '@angular/router';

export function getRemoteRoutes(): Route[] {
  return [
    {
      path: '',
      loadComponent: () =>
        import('../pages/data-retention-list/data-retention-list.component').then(m => m.DataRetentionListComponent)
    },
    {
      path: 'grid',
      loadComponent: () =>
        import('../pages/data-retention-grid/data-retention-grid.component').then(m => m.DataRetentionGridComponent)
    },
    {
      path: 'nueva-solicitud',
      loadComponent: () =>
        import('../pages/data-retention-create/data-retention-create.component').then((m) => m.DataRetentionCreateComponent),
    },
  ];
}
