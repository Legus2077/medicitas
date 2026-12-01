import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ListaCitas } from './lista-citas/lista-citas';
import { NuevaCita } from './nueva-cita/nueva-cita';
import { Cita } from './modelos';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, ListaCitas, NuevaCita],
  templateUrl: './app.html'
})
export class App {
  vista: 'lista' | 'nueva' = 'lista';
  citaEditar: Cita | null = null;

  nueva(): void {
    this.citaEditar = null;
    this.vista = 'nueva';
  }

  editar(cita: Cita): void {
    this.citaEditar = cita;
    this.vista = 'nueva';
  }

  alGuardar(): void {
    this.citaEditar = null;
    this.vista = 'lista';
  }
}
