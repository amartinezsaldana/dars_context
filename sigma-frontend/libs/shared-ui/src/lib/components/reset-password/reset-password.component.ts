import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AbstractControl, FormBuilder, FormGroup, ReactiveFormsModule, ValidationErrors, Validators } from '@angular/forms';
import { NzButtonModule } from 'ng-zorro-antd/button';
import { NzFormModule } from 'ng-zorro-antd/form';
import { NzIconModule } from 'ng-zorro-antd/icon';
import { NzInputModule } from 'ng-zorro-antd/input';


@Component({
  selector: 'ui-reset-password',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,
    NzButtonModule,
    NzFormModule,
    NzInputModule,
    NzIconModule],
  templateUrl: './reset-password.component.html',
  styleUrl: './reset-password.component.scss',
})

export class ResetPasswordComponent implements OnInit {
  resetForm!: FormGroup;

  constructor(private readonly fb: FormBuilder) {}

  ngOnInit(): void {
    this.resetForm = this.fb.group({
      username: ['admin-user', [Validators.required]],
      currentPassword: ['password', [Validators.required]],
      newPassword: ['', [Validators.required, Validators.minLength(6)]],
      confirmPassword: ['', [Validators.required]]
    });

    this.resetForm.setValidators(this.passwordMatchValidator.bind(this));
  }

  onSubmit() {
    if (this.resetForm.valid) {
      console.log(this.resetForm.value);
    }
  }

  hasPasswordMismatch(): boolean {
    return (
      this.resetForm.hasError('passwordMismatch') &&
      !!this.resetForm.get('confirmPassword')?.dirty
    );
  }

  private passwordMatchValidator(control: AbstractControl): ValidationErrors | null {
    const group = control as FormGroup;
    const newPass = group.get('newPassword')?.value;
    const confirmPass = group.get('confirmPassword')?.value;

    if (!newPass || !confirmPass) {
      return null;
    }

    return newPass === confirmPass ? null : { passwordMismatch: true };
  }
}