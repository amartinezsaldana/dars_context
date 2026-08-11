import { CommonModule } from '@angular/common';
import { Component, EventEmitter, Output } from '@angular/core';
import { RouterModule } from '@angular/router';
import { NzIconModule } from 'ng-zorro-antd/icon';
import { NzLayoutModule } from 'ng-zorro-antd/layout';
import { NzMenuModule } from 'ng-zorro-antd/menu';
import { FontAwesomeIconsModule } from '@shared-ui';
import { IconProp } from '@fortawesome/fontawesome-svg-core';


interface SidebarMenuItem {
  key: string;
  name: string;
  route?: string;
  icon?: IconProp; 
  children?: SidebarMenuItem[];
}
@Component({
  standalone: true,
  selector: 'ui-sidebar',
  templateUrl: './sidebar.component.html',
  styleUrls: ['./sidebar.component.scss'],
  imports: [
    CommonModule,
    NzLayoutModule,
    NzMenuModule,
    NzIconModule,
    RouterModule,
    FontAwesomeIconsModule
  ],
})

export class SidebarComponent {
  @Output() selectComponent = new EventEmitter<string>();

  components: SidebarMenuItem[] = [
    { key: 'mandamientos-judiciales', name: 'Mandamientos judiciales', route:'mandamientos-judiciales', icon: 'hammer' },
    { key: 'conservacion-de-datos', name: 'Conservación de datos', route:'conservacion-de-datos', icon: 'lock' },
    { key: 'intervencion', name: 'Intervención', route:'intervencion', icon: 'eye' },
    { key: 'oficios-policiales', name: 'Oficios policiales', route:'oficios-policiales', icon: 'shield' },
    { key: 'salvaguardas', name: 'Salvaguardas', route:'salvaguardas', icon: 'file-pen' },
  ];

  selectedKey = '';

  select(key: string) {
    this.selectedKey = key;
    this.selectComponent.emit(key);
  }
}
