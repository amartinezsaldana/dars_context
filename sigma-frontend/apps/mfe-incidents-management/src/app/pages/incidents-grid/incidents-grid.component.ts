import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NzLayoutComponent } from 'ng-zorro-antd/layout';

@Component({
  selector: 'incidents-grid',
  standalone: true,
  imports: [
    CommonModule,
    NzLayoutComponent,

],
  templateUrl: './incidents-grid.component.html',
  styleUrl: './incidents-grid.component.scss',
})
export class IncidentsGridComponent {}
