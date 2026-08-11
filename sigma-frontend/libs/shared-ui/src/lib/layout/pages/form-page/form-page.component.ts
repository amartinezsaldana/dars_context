import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NzSpaceModule } from 'ng-zorro-antd/space';


@Component({
  selector: 'ui-form-page',
  standalone: true,
  imports: [CommonModule, NzSpaceModule],
  templateUrl: './form-page.component.html',
  styleUrl: './form-page.component.scss',
})
export class FormPageLayoutComponent {
    @Input() title?: string;
}
