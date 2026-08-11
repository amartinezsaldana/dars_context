import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';

import { NzMenuModule } from 'ng-zorro-antd/menu';
import { NzAvatarModule } from 'ng-zorro-antd/avatar';
import { RouterModule } from '@angular/router';

import menuItems from './menu-items.json';
import { MainMenuComponent, SettingsMenuComponent, HelpMenuComponent, UserMenuComponent } from '@shared-ui';
import { NzHeaderComponent } from 'ng-zorro-antd/layout';
import { NzSpaceItemDirective, NzSpaceModule } from "ng-zorro-antd/space";
import { NzIconModule } from 'ng-zorro-antd/icon';
import { AuthService } from '@shared-services';
@Component({
  selector: 'ui-header',
  standalone: true,
  imports: [
    NzHeaderComponent,
    NzMenuModule,
    NzAvatarModule,
    RouterModule,
    CommonModule,
    MainMenuComponent,
    UserMenuComponent,
    SettingsMenuComponent,
    NzSpaceModule,
    NzSpaceItemDirective,
    NzIconModule,
    SettingsMenuComponent,
    HelpMenuComponent
],
  templateUrl: './header.component.html',
  styleUrl: './header.component.scss'
})
export class HeaderComponent {
  @Input() menuItems = menuItems;
  @Input() showUserMenu = true
  @Input() showSettingsMenu = true
  @Input() showHelpMenu = true
  @Input() showLogout = true

  constructor(private readonly authService: AuthService) {}

  openPDF() {
    window.open('/assets/downloads/user-manual.pdf', '_blank')
  }

  logout() {
    this.authService.logout();
  }
}
