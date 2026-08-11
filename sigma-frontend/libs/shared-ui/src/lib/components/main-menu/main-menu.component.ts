import { Component, EventEmitter, Input, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NzMenuModule } from 'ng-zorro-antd/menu';
import { NavigationEnd, Router } from '@angular/router';
import { NzIconModule } from 'ng-zorro-antd/icon';
import { NzButtonModule } from 'ng-zorro-antd/button';
import { NzInputModule } from 'ng-zorro-antd/input';
import { FormsModule } from '@angular/forms';
import { SearchboxComponent } from "@shared-ui";

@Component({
  selector: 'ui-main-menu',
  standalone: true,
  templateUrl: './main-menu.component.html',
  styleUrls: ['./main-menu.component.scss'],
  imports: [
    CommonModule, 
    NzButtonModule, 
    NzMenuModule, 
    NzIconModule, 
    NzInputModule, 
    FormsModule, 
    SearchboxComponent
  ]

})
export class MainMenuComponent {
  @Input() menuItems: { label: string; route: string;  children?: { label: string; route: string }[]; }[] = [];
  @Input() nzMode: 'horizontal' | 'vertical' = 'horizontal';
  @Input() nzTheme: 'light' | 'dark' = 'light';
  @Input() title = 'SIGMA';
  @Input() showSearchbox = true;


  isCollapsed = false;

  selectedMenu = 'home';
  
  constructor(private router: Router) {
    this.router.events.subscribe(event => {
      if (event instanceof NavigationEnd) {
        const url = event.urlAfterRedirects;
        if (url.startsWith('/components')) {
          this.selectedMenu = 'components';
        } else if (url.startsWith('/help')) {
          this.selectedMenu = 'help';
        } else {
          this.selectedMenu = 'home';
        }
      }
    });
  }

  navigate(path: string) {
    this.selectedMenu = path;
    this.router.navigate([path]);
  }

  toggleCollapsed(): void {
    this.isCollapsed = !this.isCollapsed;
  }
}
