import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Cita, CitaRequest, Medico, Paciente, PacienteRequest } from '../modelos';

/**
 * Único punto de acceso HTTP al backend Spring Boot (puerto 8081).
 * Evita repetir URLs y permite cambiar el host en un solo lugar.
 */
@Injectable({ providedIn: 'root' })
export class ApiService {
  private readonly base = 'http://localhost:8081/api';

  constructor(private http: HttpClient) {}

  listarCitas(texto: string, estado: string): Observable<Cita[]> {
    let params = new HttpParams();
    if (texto) params = params.set('texto', texto);
    if (estado) params = params.set('estado', estado);
    return this.http.get<Cita[]>(`${this.base}/citas`, { params });
  }

  medicos(): Observable<Medico[]> {
    return this.http.get<Medico[]>(`${this.base}/medicos`);
  }

  pacientes(): Observable<Paciente[]> {
    return this.http.get<Paciente[]>(`${this.base}/pacientes`);
  }

  horarios(medicoId: number, fecha: string): Observable<string[]> {
    return this.http.get<string[]>(`${this.base}/horarios`, {
      params: { medicoId: String(medicoId), fecha }
    });
  }

  crear(cita: CitaRequest): Observable<Cita> {
    return this.http.post<Cita>(`${this.base}/citas`, cita);
  }

  obtenerCita(id: number): Observable<Cita> {
    return this.http.get<Cita>(`${this.base}/citas/${id}`);
  }

  actualizar(id: number, cita: CitaRequest): Observable<Cita> {
    return this.http.put<Cita>(`${this.base}/citas/${id}`, cita);
  }

  crearPaciente(paciente: PacienteRequest): Observable<Paciente> {
    return this.http.post<Paciente>(`${this.base}/pacientes`, paciente);
  }

  eliminar(id: number): Observable<void> {
    return this.http.delete<void>(`${this.base}/citas/${id}`);
  }
}
