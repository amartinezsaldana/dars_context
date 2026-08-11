import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { LayoutComponent } from '@shared-ui';
import { RouterOutlet } from "@angular/router";

@Component({
  selector: 'shell-layout',
  standalone: true,
  imports: [
    CommonModule,
    LayoutComponent,
    RouterOutlet
],
  templateUrl: './layout-shell.component.html',
  styleUrl: './layout-shell.component.scss',
})
export class LayoutShellComponent {}
