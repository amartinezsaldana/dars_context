import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NzLayoutComponent } from 'ng-zorro-antd/layout';

@Component({
  selector: 'Portability-grid',
  standalone: true,
  imports: [
    CommonModule,
    NzLayoutComponent,

],
  templateUrl: './Portability-grid.component.html',
  styleUrl: './Portability-grid.component.scss',
})
export class PortabilityGridComponent {}
