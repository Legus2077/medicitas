import { Component, EventEmitter, Input, OnChanges, OnInit, Output, SimpleChanges } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../servicio/api.service';
import { Cita, CitaRequest, Medico, Paciente, PacienteRequest } from '../modelos';

/** Registra o edita citas usando médicos, pacientes y horarios del API. */
@Component({
  selector: 'app-nueva-cita',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './nueva-cita.html'
})
export class NuevaCita implements OnInit, OnChanges {
  @Input() citaEditar: Cita | null = null;
  @Output() guardado = new EventEmitter<Cita>();
  @Output() cancelar = new EventEmitter<void>();

  medicos: Medico[] = [];
  pacientes: Paciente[] = [];
  horarios: string[] = [];
  mensaje = '';
  error = '';
  mostrarNuevoPaciente = false;
  guardandoPaciente = false;

  modelo: CitaRequest = this.vacio();
  nuevoPaciente: PacienteRequest = this.pacienteVacio();

  estados = ['PROGRAMADA', 'CONFIRMADA', 'ATENDIDA', 'CANCELADA'];

  constructor(private api: ApiService) {}

  ngOnInit(): void {
    this.cargarCatalogos();
  }

  ngOnChanges(changes: SimpleChanges): void {
    if (changes['citaEditar']) {
      this.cargarDesdeInput();
    }
  }

  get editando(): boolean {
    return !!this.citaEditar?.id;
  }

  cargarCatalogos(): void {
    this.api.medicos().subscribe({
      next: data => { this.medicos = data; this.cargarHorarios(); },
      error: () => { this.error = 'No se pudieron cargar los médicos.'; }
    });
    this.api.pacientes().subscribe({
      next: data => { this.pacientes = data; },
      error: () => { this.error = 'No se pudieron cargar los pacientes.'; }
    });
  }

  cargarDesdeInput(): void {
    this.mensaje = '';
    this.error = '';
    if (this.citaEditar) {
      this.modelo = {
        id: this.citaEditar.id,
        pacienteId: this.citaEditar.pacienteId,
        medicoId: this.citaEditar.medicoId,
        fecha: this.citaEditar.fecha,
        hora: this.normalizarHora(this.citaEditar.hora),
        estado: this.citaEditar.estado,
        motivo: this.citaEditar.motivo ?? ''
      };
      this.cargarHorarios();
    } else {
      this.modelo = this.vacio();
      this.horarios = [];
    }
  }

  cargarHorarios(): void {
    if (this.modelo.medicoId && this.modelo.fecha) {
      this.api.horarios(this.modelo.medicoId, this.modelo.fecha).subscribe({
        next: data => {
          const actual = this.normalizarHora(this.modelo.hora);
          this.horarios = data;
          if (this.editando && actual && !this.horarios.includes(actual)) {
            this.horarios = [actual, ...this.horarios];
          }
        },
        error: () => { this.horarios = []; }
      });
    } else {
      this.horarios = [];
    }
  }

  guardarPacienteRapido(): void {
    this.error = '';
    this.mensaje = '';
    if (!this.nuevoPaciente.dni || !this.nuevoPaciente.nombres) {
      this.error = 'DNI y nombres son obligatorios para el paciente.';
      return;
    }
    this.guardandoPaciente = true;
    this.api.crearPaciente(this.nuevoPaciente).subscribe({
      next: paciente => {
        this.pacientes = [...this.pacientes, paciente].sort((a, b) => a.nombres.localeCompare(b.nombres));
        this.modelo.pacienteId = paciente.id;
        this.nuevoPaciente = this.pacienteVacio();
        this.mostrarNuevoPaciente = false;
        this.guardandoPaciente = false;
        this.mensaje = `Paciente ${paciente.nombres} registrado y seleccionado.`;
      },
      error: err => {
        this.error = err?.error?.error ?? 'No se pudo registrar el paciente.';
        this.guardandoPaciente = false;
      }
    });
  }

  guardar(): void {
    this.mensaje = '';
    this.error = '';
    if (!this.modelo.pacienteId || !this.modelo.medicoId || !this.modelo.fecha || !this.modelo.hora) {
      this.error = 'Complete paciente, médico, fecha y hora.';
      return;
    }
    const request: CitaRequest = {
      ...this.modelo,
      hora: this.normalizarHora(this.modelo.hora),
      motivo: this.modelo.motivo?.trim() ?? ''
    };

    const obs = this.editando && this.modelo.id
      ? this.api.actualizar(this.modelo.id, request)
      : this.api.crear(request);

    obs.subscribe({
      next: cita => {
        this.mensaje = this.editando
          ? `Cita #${cita.id} actualizada correctamente.`
          : `Cita #${cita.id} registrada para ${cita.paciente} con ${cita.medico}.`;
        if (this.editando) {
          this.guardado.emit(cita);
        } else {
          this.modelo.hora = '';
          this.modelo.motivo = '';
          this.cargarHorarios();
        }
      },
      error: err => {
        this.error = err?.error?.error ?? 'No se pudo guardar la cita.';
      }
    });
  }

  cancelarEdicion(): void {
    this.cancelar.emit();
  }

  private normalizarHora(hora: string): string {
    return hora ? hora.slice(0, 5) : '';
  }

  private vacio(): CitaRequest {
    return {
      id: null,
      pacienteId: null,
      medicoId: null,
      fecha: new Date().toISOString().slice(0, 10),
      hora: '',
      estado: 'PROGRAMADA',
      motivo: ''
    };
  }

  private pacienteVacio(): PacienteRequest {
    return { dni: '', nombres: '', telefono: '', correo: '' };
  }
}