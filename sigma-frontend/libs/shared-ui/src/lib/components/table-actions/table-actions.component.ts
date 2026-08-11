import { Component } from '@angular/core';
import { NzButtonModule } from 'ng-zorro-antd/button';
import { NzIconModule, NzIconService } from 'ng-zorro-antd/icon';

import { LeftOutline, RightOutline } from '@ant-design/icons-angular/icons';
import { NzSpaceModule } from 'ng-zorro-antd/space';
@Component({
  selector: 'ui-table-actions',
  standalone: true,
  imports: [
    NzButtonModule,
    NzIconModule,
    NzSpaceModule 
    
  ],
  templateUrl: './table-actions.component.html',
  styleUrl: './table-actions.component.scss'
})
export class TableActionsComponent {

  constructor(
    private readonly iconService: NzIconService
  ) {
    this.iconService.addIcon(LeftOutline, RightOutline);
  }
}
