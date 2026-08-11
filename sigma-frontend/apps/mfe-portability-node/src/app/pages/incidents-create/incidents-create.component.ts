import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { UserDataComponent, CourtOrderComponent } from '@shared-ui';

@Component({
  selector: 'app-incidents-create',
  standalone: true,
  imports: [CommonModule, UserDataComponent, CourtOrderComponent],
  templateUrl: './incidents-create.component.html',
  styleUrl: './incidents-create.component.scss',
})
export class IncidentsCreateComponent {}
