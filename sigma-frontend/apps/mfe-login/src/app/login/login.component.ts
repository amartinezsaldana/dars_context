import { Component, inject, Injector, OnInit, runInInjectionContext } from '@angular/core';
import { FormGroup, NonNullableFormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';

import { NzButtonModule } from 'ng-zorro-antd/button';
import { NzCheckboxModule } from 'ng-zorro-antd/checkbox';
import { NzFormModule } from 'ng-zorro-antd/form';
import { NzIconModule } from 'ng-zorro-antd/icon';
import { NzInputModule } from 'ng-zorro-antd/input';
import { FontAwesomeModule } from "@fortawesome/angular-fontawesome";
import { FontAwesomeIconsModule, ResetPasswordComponent } from '@shared-ui';
import { NzModalModule, NzModalService } from 'ng-zorro-antd/modal';
import { Router } from '@angular/router';
import { NzLayoutComponent } from "ng-zorro-antd/layout";



@Component({
  standalone: true,
  selector: 'login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.scss'],
  imports: [
    ReactiveFormsModule,
    NzButtonModule,
    NzCheckboxModule,
    NzFormModule,
    NzInputModule,
    NzIconModule,
    FontAwesomeModule,
    FontAwesomeIconsModule,
    NzLayoutComponent,
    NzModalModule
],
})

export class LoginComponent implements OnInit {

  validateForm: FormGroup;
  private readonly injector = inject(Injector);
  private readonly fb = inject(NonNullableFormBuilder);
  constructor(
    private readonly modal: NzModalService,
    private readonly router: Router
  ) {
    this.validateForm = new FormGroup({});
  }
  ngOnInit(): void {
      runInInjectionContext(this.injector, () => {
        // Initialization logic here, if needed
          this.validateForm = this.fb.group({
            username: this.fb.control('', [Validators.required]),
            password: this.fb.control('', [Validators.required]),
            remember: this.fb.control(true)
          });
      })
  }

  submitForm(): void {
    if (this.validateForm.valid) {
      console.log('submit', this.validateForm.value);
    } else {
      Object.values(this.validateForm.controls).forEach(control => {
        if (control.invalid) {
          control.markAsDirty();
          control.updateValueAndValidity({ onlySelf: true });
        }
      });
    }
  }

  resetPassword() {
    this.modal.create({
      nzTitle: 'Restablecer Contraseña',
      nzContent: ResetPasswordComponent,
      nzWidth: '500px',
      nzFooter: null,
      nzCentered: true,
    });
  }

  login() {
    // Simula login guardando un token en localStorage
    localStorage.setItem('auth_token', 'fake-token');

    // Redirige al shell
    this.router.navigate(['/inicio']);
  }

}

