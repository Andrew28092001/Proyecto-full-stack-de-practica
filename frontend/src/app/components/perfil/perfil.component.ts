import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { UsuarioService } from '../../services/usuario.service';
import { AuthService } from '../../services/auth.service';
import { Usuario } from '../../models/usuario.model';

@Component({
  selector: 'app-perfil',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './perfil.component.html',
  styleUrl: './perfil.component.css'
})
export class PerfilComponent implements OnInit {
  usuario: Usuario | null = null;
  isLoading: boolean = true;
  errorMessage: string = '';

  constructor(
    private usuarioService: UsuarioService,
    private authService: AuthService,
    private router: Router,
    private cdr: ChangeDetectorRef  // ← AGREGADO para forzar detección de cambios
  ) {}

  ngOnInit(): void {
    this.cargarPerfil();
  }

  cargarPerfil(): void {
  this.usuarioService.obtenerPerfil().subscribe({
    next: (data) => {
      this.usuario = data;
      this.isLoading = false;
      this.cdr.detectChanges();
    },
    error: (error) => {
      console.error('Error al cargar perfil:', error);
      this.errorMessage = 'Error al cargar el perfil';
      this.isLoading = false;
      this.cdr.detectChanges();
    }
  });
}

  cerrarSesion(): void {
    this.authService.logout();
    this.router.navigate(['/login']);
  }
}