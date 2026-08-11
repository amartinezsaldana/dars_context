import { Routes } from '@angular/router';
import { LayoutShellComponent } from './pages/components/layout-shell/layout-shell.component';
import { authGuard } from './guards/app.guard';

export const routes: Routes = [
    // {
    //     path: '**', 
    //     redirectTo: 'inicio'
    // },
    {
        path: '',
        component: LayoutShellComponent, 
        canActivate: [authGuard],
        children: [
            {
                path: 'inicio',
                loadComponent: () => import('./pages/home/home.component').then(m => m.HomePageComponent)
            },
            {
                path: 'investigaciones',
                loadComponent: () => import('./pages/research/research.component').then(m => m.ResearchPageComponent),
                children: [
                    {
                        path: '',
                        pathMatch: 'full',
                        redirectTo: 'mandamientos-judiciales', 
                    },
                    {
                        path: 'mandamientos-judiciales',
                        loadChildren: () =>
                            import('court-orders/Routes').then((m: any)=> m.getRemoteRoutes()),
                    },  
                    {
                        path: 'conservacion-de-datos',
                        loadChildren: () =>
                            import('data-retention/Routes').then((m: any)=> m.getRemoteRoutes()),
                    },
                    {
                        path: 'intervencion',
                        loadChildren: () =>
                            import('interventions/Routes').then((m: any)=> m.getRemoteRoutes()),
                    },
                    {
                        path: 'oficios-policiales',
                        loadChildren: () =>
                            import('police-reports/Routes').then((m: any)=> m.getRemoteRoutes()),
                    },
                    {
                        path: 'salvaguardas',
                        loadChildren: () =>
                            import('safeguards/Routes').then((m: any)=> m.getRemoteRoutes()),
                    },
                ],
            },
            {
                path: 'gestion-incidencias',
                loadChildren: () =>
                        import('incidents-management/Routes').then((m: any)=> m.getRemoteRoutes()),

            },
            {
                path: 'nodo-portabilidad',
                loadChildren: () =>
                        import('portability-node/Routes').then((m: any)=> m.getRemoteRoutes()),

            }
        ]
    } ,

    {
        path: 'mfe-login',
        loadChildren: () =>
            import('login/Routes').then((m: any)=> m.getRemoteRoutes()),
    },
];
