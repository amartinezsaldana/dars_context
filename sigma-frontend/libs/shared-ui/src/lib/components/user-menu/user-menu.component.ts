import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NzDropDownModule } from 'ng-zorro-antd/dropdown';
import { NzMenuModule } from 'ng-zorro-antd/menu';
import { NzIconModule } from 'ng-zorro-antd/icon';
import { HttpClientModule } from '@angular/common/http';
import { NzBadgeModule } from 'ng-zorro-antd/badge';

import { ResetPasswordComponent, UserModifyDataComponent } from '@shared-ui';
import { NzModalService } from 'ng-zorro-antd/modal';

interface Role {
  name: string;
  group: string;
}
@Component({
  selector: 'ui-user-menu',
  standalone: true,
  imports: [
    CommonModule, 
    HttpClientModule, 
    NzDropDownModule, 
    NzMenuModule, 
    NzBadgeModule,
    NzIconModule
  ],
  templateUrl: './user-menu.component.html',
  styleUrl: './user-menu.component.scss'
})
export class UserMenuComponent {


  username = 'AIadmin41';

  roles: Role[] = [
    { name: 'Administrador', group: 'Grupo1' },
    { name: 'Gestor', group: 'Grupo2' },
    { name: 'Usuario', group: 'Grupo3' },
  ];

  selectedRole = this.roles[0].name;
  selectedGroup = this.roles[0].group;

  constructor(private readonly modal: NzModalService) {}

  selectRole(role: Role) {
    this.selectedRole = role.name;
    this.selectedGroup = role.group;
  }

  resetPassword() {
    this.modal.create({
      nzTitle: 'Cambiar Contraseña',
      nzContent: ResetPasswordComponent,
      nzWidth: '500px',
      nzFooter: null,
      nzCentered: true,
    });
  }

  openUserModifyModal() {
      this.modal.create({
      nzTitle: 'Modificar datos de usuario',
      nzContent: UserModifyDataComponent,
      nzWidth: '500px',
      nzFooter: null,
      nzCentered: true,
    });
  }

  openNotificationsPanel() {
    throw new Error('Method not implemented.');
  }
}
