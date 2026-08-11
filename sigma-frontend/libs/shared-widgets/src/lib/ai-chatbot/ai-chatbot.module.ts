import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { NZ_ICONS } from 'ng-zorro-antd/icon';
import { IconDefinition } from '@ant-design/icons-angular';
import { MessageOutline, SearchOutline } from '@ant-design/icons-angular/icons';

const icons: IconDefinition[] = [MessageOutline, SearchOutline];

@NgModule({
  imports: [
    CommonModule,
    FormsModule
  ],
  providers: [
    { provide: NZ_ICONS, useValue: icons }
  ],
})
export class AiChatbotModule {}
