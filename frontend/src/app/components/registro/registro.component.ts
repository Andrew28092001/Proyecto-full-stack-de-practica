import { Component, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-registro',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterLink],
  templateUrl: './registro.component.html',
  styleUrl: './registro.component.css'
})
export class RegistroComponent {
  registroForm: FormGroup;
  errorMessage: string = '';
  isLoading: boolean = false;

  constructor(
    private fb: FormBuilder,
    private authService: AuthService,
    private router: Router,
    private cdr: ChangeDetectorRef  // ← SOLUCIÓN: Agregar ChangeDetectorRef
  ) {
    this.registroForm = this.fb.group({
      nombre: ['', [Validators.required, Validators.minLength(3)]],
      email: ['', [Validators.required, Validators.email]],
      password: ['', [Validators.required, Validators.minLength(6)]],
      confirmarPassword: ['', [Validators.required]]
    }, {
      validators: this.passwordsMatchValidator
    });
  }

  passwordsMatchValidator(form: FormGroup) {
    const password = form.get('password');
    const confirmarPassword = form.get('confirmarPassword');

    if (password && confirmarPassword && password.value !== confirmarPassword.value) {
      confirmarPassword.setErrors({ passwordMismatch: true });
      return { passwordMismatch: true };
    } else {
      if (confirmarPassword?.hasError('passwordMismatch')) {
        confirmarPassword.setErrors(null);
      }
      return null;
    }
  }

  onSubmit(): void {
    if (this.registroForm.valid) {
      this.isLoading = true;
      this.errorMessage = '';

      this.authService.registro(this.registroForm.value).subscribe({
        next: (response) => {
          console.log('✅ Registro exitoso', response);
          this.router.navigate(['/perfil']);
        },
        error: (error) => {
          console.error('❌ Error en registro', error);
          
          if (error.error && error.error.mensaje) {
            this.errorMessage = error.error.mensaje;
          } else {
            this.errorMessage = 'Error al registrarse. Intenta nuevamente.';
          }
          
          this.isLoading = false;
          
          // ⭐ SOLUCIÓN: Forzar detección de cambios
          this.cdr.detectChanges();
          
          console.log('📝 Mensaje de error asignado:', this.errorMessage);
        },
        complete: () => {
          this.isLoading = false;
        }
      });
    } else {
      Object.keys(this.registroForm.controls).forEach(key => {
        this.registroForm.get(key)?.markAsTouched();
      });
    }
  }

  get nombre() { return this.registroForm.get('nombre'); }
  get email() { return this.registroForm.get('email'); }
  get password() { return this.registroForm.get('password'); }
  get confirmarPassword() { return this.registroForm.get('confirmarPassword'); }
}