import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AdditionalPetitionDataComponent, PetitionComponent, CourtOrderComponent, UserDataComponent } from "@shared-ui";
import { NzModalModule } from 'ng-zorro-antd/modal';
import { NzButtonModule } from 'ng-zorro-antd/button';
import { DataRetention } from '@shared-types';

@Component({
  selector: 'incidents-edit',
  standalone: true,
  imports: [
    CommonModule, 
    AdditionalPetitionDataComponent, 
    PetitionComponent, 
    CourtOrderComponent, 
    UserDataComponent, 
    NzButtonModule,
    NzModalModule
  ],
  templateUrl: './incidents-edit.component.html',
  styleUrl: './incidents-edit.component.scss',
})

export class IncidentsEditComponent {
  @Input() footerButtons: { label: string, type: string, onClick?: () => void }[] = [];

  dataRetention: DataRetention | undefined;
}
