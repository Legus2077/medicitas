import { Component, EventEmitter, OnInit, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../servicio/api.service';
import { Cita } from '../modelos';

/** App Angular 1: consulta y filtra citas al backend Spring Boot. */
@Component({
  selector: 'app-lista-citas',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './lista-citas.html'
})
export class ListaCitas implements OnInit {
  @Output() editar = new EventEmitter<Cita>();
  citas: Cita[] = [];
  texto = '';
  estado = '';
  estados = ['PROGRAMADA', 'CONFIRMADA', 'ATENDIDA', 'CANCELADA'];
  cargando = false;
  mensaje = '';
  error = '';

  constructor(private api: ApiService) {}

  ngOnInit(): void {
    this.cargar();
  }

  cargar(): void {
    this.cargando = true;
    this.error = '';
    this.api.listarCitas(this.texto, this.estado).subscribe({
      next: data => {
        this.citas = data;
        this.cargando = false;
      },
      error: () => {
        this.error = 'No se pudo cargar la agenda. Verifica que el servicio esté disponible.';
        this.cargando = false;
      }
    });
  }

  borrar(cita: Cita): void {
    if (!confirm(`¿Eliminar la cita #${cita.id}?`)) return;
    this.api.eliminar(cita.id).subscribe({
      next: () => {
        this.mensaje = `Cita #${cita.id} eliminada.`;
        this.cargar();
      },
      error: () => { this.error = 'No se pudo eliminar la cita.'; }
    });
  }
}
