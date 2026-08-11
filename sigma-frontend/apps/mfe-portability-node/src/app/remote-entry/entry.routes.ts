
import { Route } from '@angular/router';
import { IncidentsEditComponent } from '../pages/incidents-edit/incidents-edit.component';

export function getRemoteRoutes(): Route[] {
  return [
    {
      path: '',
      loadComponent: () =>
        import('../pages/incidents-edit/incidents-edit.component').then(m => m.IncidentsEditComponent)
    }
  ];
} 

// Esta es la clave para que otros MFEs puedan importar el componente
export function getRemoteComponents(): { IncidentsEditComponent: typeof IncidentsEditComponent } {
  return {
    IncidentsEditComponent
  };
}
