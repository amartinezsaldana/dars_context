
import { Component, CUSTOM_ELEMENTS_SCHEMA, Injector, Input } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { NzInputModule } from 'ng-zorro-antd/input';
import { NzButtonModule } from 'ng-zorro-antd/button';
import { NzBadgeModule } from 'ng-zorro-antd/badge';
import { NzIconModule, NzIconService } from 'ng-zorro-antd/icon';
import { MessageFill, MessageOutline, SearchOutline, SendOutline } from '@ant-design/icons-angular/icons';
import 'deep-chat';

@Component({
  selector: 'widget-ai-chatbot',
  standalone: true,
  templateUrl: './ai-chatbot.component.html',
  styleUrls: ['./ai-chatbot.component.scss'],
  imports: [
    CommonModule,
    FormsModule,
    NzInputModule,
    NzButtonModule,
    NzBadgeModule,
    NzIconModule,
  ],
  schemas: [CUSTOM_ELEMENTS_SCHEMA],
})
export class AiChatbotComponent {
  @Input() title = 'Chatbot';
  @Input() showTitle: boolean = false;

  // 🔽 Nuevas propiedades para iconos personalizados
  @Input() iconPath: string | null = null;
  @Input() sendIconPath: string | null = null;

  messages: { from: 'user' | 'bot', text: string }[] = [];
  userInput = '';
  chatVisible = false;

  constructor(private injector: Injector, private iconService: NzIconService) {
    this.iconService.addIcon(MessageOutline, MessageFill, SearchOutline, SendOutline);
  }

  toggleChat(): void {
    this.chatVisible = !this.chatVisible;
  }

  sendMessage() {
    if (!this.userInput.trim()) return;

    this.messages.push({ from: 'user', text: this.userInput });

    const response = this.generateFakeResponse(this.userInput);
    this.messages.push({ from: 'bot', text: response });

    this.userInput = '';
  }

  generateFakeResponse(message: string): string {
    return `🤖 Respuesta simulada a: "${message}"`;
  }
}
