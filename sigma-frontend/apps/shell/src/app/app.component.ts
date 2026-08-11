import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { LayoutComponent } from '@shared-ui';
import { HttpClientModule } from '@angular/common/http';
@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, LayoutComponent, HttpClientModule ],
  templateUrl: './app.component.html',
})
export class AppComponent {
  title = 'shell';
  showFooter = false;
}
