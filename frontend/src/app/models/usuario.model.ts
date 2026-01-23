export interface Usuario {
  id: number;
  nombre: string;
  email: string;
  createdAt: string | Date;  // ← Puede venir como string desde el backend
}

export interface RegistroRequest {
  nombre: string;
  email: string;
  password: string;
  confirmarPassword: string;
}

export interface LoginRequest {
  email: string;
  password: string;
}

export interface AuthResponse {
  token: string;
  tipo: string;
  email: string;
  nombre: string;
}