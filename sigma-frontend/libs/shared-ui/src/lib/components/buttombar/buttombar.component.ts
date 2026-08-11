import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NzButtonModule } from 'ng-zorro-antd/button';
import { NzIconModule } from 'ng-zorro-antd/icon';
import { NzDropDownModule } from 'ng-zorro-antd/dropdown';
import { NzMenuModule } from 'ng-zorro-antd/menu';

export interface ActionButton {
  id: string;
  label: string;
  icon: string;
  action?: () => void;
  dropdown?: DropdownItem[];
}

export interface DropdownItem {
  label: string;
  action?: () => void;
}

@Component({
  selector: 'lib-buttombar',
  standalone: true,
  imports: [CommonModule, NzButtonModule, NzIconModule, NzDropDownModule, NzMenuModule],
  templateUrl: './buttombar.component.html',
  styleUrl: './buttombar.component.scss',
})

export class ButtombarComponent {
  @Input() buttons: ActionButton[] = [];

  onButtonClick(button: ActionButton): void {
    if (button.action) {
      button.action();
    }
  }

  onDropdownItemClick(item: DropdownItem): void {
    if (item.action) {
      item.action();
    }
  }
}
