import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NzPageHeaderModule } from 'ng-zorro-antd/page-header';
import { NzBreadCrumbModule } from 'ng-zorro-antd/breadcrumb';
import { NzButtonModule } from 'ng-zorro-antd/button';
import { NzGridModule } from 'ng-zorro-antd/grid';
import { NzIconModule } from 'ng-zorro-antd/icon';
import { NzSpaceModule } from 'ng-zorro-antd/space';
import { NzMenuModule } from 'ng-zorro-antd/menu';
import { NzDropDownModule } from 'ng-zorro-antd/dropdown';
import { NzTagModule } from 'ng-zorro-antd/tag';
import { NzTypographyModule } from 'ng-zorro-antd/typography';
import { ActionButton, ButtombarComponent } from "../buttombar/buttombar.component";

@Component({
  selector: 'lib-page-header',
  standalone: true,
  imports: [
    CommonModule,
    NzBreadCrumbModule,
    NzButtonModule,
    NzGridModule,
    NzIconModule,
    NzPageHeaderModule,
    NzSpaceModule,
    NzMenuModule,
    NzDropDownModule,
    NzIconModule,
    NzTagModule,
    NzTypographyModule,
    ButtombarComponent
],
  templateUrl: './page-header.component.html',
  styleUrl: './page-header.component.scss',
})

export class PageHeaderComponent {
  buttons: ActionButton[] = [
    {
      id: 'edit',
      label: 'Edit',
      icon: 'edit',
      action: () => console.log('Edit action triggered'),
    },
    {
      id: 'delete',
      label: 'Delete',
      icon: 'delete',
      action: () => console.log('Delete action triggered'),
    },
    {
      id: 'duplicate',
      label: 'Duplicate',
      icon: 'copy',
      action: () => console.log('Duplicate action triggered'),
    },
    {
      id: 'share',
      label: 'Share',
      icon: 'download',
      action: () => console.log('Share action triggered'),
    },
    {
      id: 'archive',
      label: 'Archive',
      icon: 'check',
      action: () => console.log('Archive action triggered'),
    },
    {
      id: 'more',
      label: 'More',
      icon: 'more',
      dropdown: [
        { label: 'Option 1', action: () => console.log('Option 1 selected') },
        { label: 'Option 2', action: () => console.log('Option 2 selected') },
      ],
    },  
  ];
  // props a pasar
  // title: string;
  // breadcrumb: string[];
  // tags: string[];
  // metadata: string[];
  // extra: string[];
  // actions: { label: string, icon: string }[];
}
