import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NzButtonModule } from 'ng-zorro-antd/button';
@Component({
  selector: 'ui-report-page',
  standalone: true,
  imports: [
    CommonModule,
    NzButtonModule],
  templateUrl: './report-page.component.html',
  styleUrl: './report-page.component.scss',
})
export class ReportPageLayoutComponent {
  @Input() title?: string;
}

