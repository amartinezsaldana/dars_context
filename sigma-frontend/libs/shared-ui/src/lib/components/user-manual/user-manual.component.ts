import { Component, Inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { SafeUrlPipe } from '@shared-ui';
import { NZ_MODAL_DATA } from 'ng-zorro-antd/modal';

@Component({
  selector: 'ui-user-manual',
  standalone: true,
  imports: [
    CommonModule,
    SafeUrlPipe 
  ],
  templateUrl: './user-manual.component.html',
  styleUrl: './user-manual.component.scss',
})

export class UserManualComponent {
    constructor(
      @Inject(NZ_MODAL_DATA) public data: { url: string; title: string }) {}
}
