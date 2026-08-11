import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NzButtonModule } from 'ng-zorro-antd/button';

@Component({
  selector: 'ui-product-info',
  standalone: true,
  imports: [CommonModule, NzButtonModule],
  templateUrl: './product-info.component.html',
  styleUrl: './product-info.component.scss',
})
export class ProductInfoComponent {
  @Input() productVersion = '3.14.0';
  @Input() logos: string[] = [];
  @Input() software = 'Registros remotos';
  @Input() licenseValidity = 'Permanente';
  @Input() licenseNumber = 'L121288813';
  @Input() title = 'Información del Producto'; 
  @Input() visible = true;

  // visible = true;

  close() { this.visible = false; }
}
