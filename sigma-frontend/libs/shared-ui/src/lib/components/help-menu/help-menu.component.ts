import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClientModule } from '@angular/common/http';
import { NzDropDownModule } from 'ng-zorro-antd/dropdown';
import { NzIconModule } from 'ng-zorro-antd/icon';
import { NzMenuModule } from 'ng-zorro-antd/menu';
import { NzModalService, NzModalModule } from 'ng-zorro-antd/modal';
import { UserManualComponent, ProductInfoComponent } from '@shared-ui';

@Component({
  selector: 'ui-help-menu',
  standalone: true,
  imports: [
    CommonModule, HttpClientModule, NzIconModule, NzDropDownModule, NzMenuModule, NzModalModule],
  templateUrl: './help-menu.component.html',
  styleUrl: './help-menu.component.scss',
})
export class HelpMenuComponent {
  @Input() urlDocument: string = '';

  constructor(
    private readonly modal: NzModalService
  ) {}

  openUserManual(): void {
    this.modal.create({
      nzTitle: 'Manual de Usuario SIGMA 3.0',
      nzContent: UserManualComponent,
      nzData: {
        url: this.urlDocument,
        title: 'Manual de Usuario SIGMA 3.0'
      },
      nzWidth: '80vw',
      nzFooter: null,
      nzCentered: true,
    });
  }

  openProductInfo(): void {
    this.modal.create({
      nzTitle: 'Información del Producto',
      nzContent: ProductInfoComponent,
      nzWidth: '40vw',
      nzFooter: null,
      nzCentered: true,
    });
  }
}
