import { Component, EventEmitter, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { NzIconModule } from 'ng-zorro-antd/icon';
import { NzInputModule } from 'ng-zorro-antd/input';

@Component({
  selector: 'ui-searchbox',
  standalone: true,
  imports: [CommonModule, FormsModule, NzIconModule, NzInputModule],
  templateUrl: './searchbox.component.html',
  styleUrl: './searchbox.component.scss',
})

export class SearchboxComponent {
    @Output() searchSubmitted = new EventEmitter<string>();
    
    expanded: boolean = false;
    searchQuery: string | null = null;

    toggleSearch() {
      this.expanded = !this.expanded;
    }

    closeSearch() {
      setTimeout(() => {
        this.expanded = false;
      }, 150); 
    }
}
