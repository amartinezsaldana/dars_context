import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { loadRemote } from '@module-federation/enhanced/runtime';

const routes: Routes = [
  {
    path: 'mfe-login',
    loadComponent: () =>
      loadRemote('mfe-login/LoginComponent').then((m: any) => m.LoginComponent),
  },

  // { path: '**', redirectTo: '', pathMatch: 'full' },
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule],
})
export class AppRoutingModule {}
