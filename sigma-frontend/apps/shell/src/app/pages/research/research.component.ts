import { Component } from '@angular/core';
import { NzLayoutModule } from 'ng-zorro-antd/layout';
import { SidebarComponent } from '@shared-ui';
import { RouterOutlet } from '@angular/router';


@Component({
  standalone: true,
  selector: 'research-components',
  imports: [
    NzLayoutModule,
    SidebarComponent,
    RouterOutlet
  ],
  templateUrl: './research.component.html',
  styleUrl: './research.component.scss'
})

export class ResearchPageComponent {
  selectedComponent: string | null = null;

  onSelectComponent(componentName: string) {
    this.selectedComponent = componentName;
  }
}

