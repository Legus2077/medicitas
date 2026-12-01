// Modelos compartidos por las dos aplicaciones Angular.

export interface Cita {
  id: number;
  pacienteId: number;
  paciente: string;
  medicoId: number;
  medico: string;
  fecha: string;
  hora: string;
  estado: string;
  motivo: string | null;
}

export interface Medico {
  id: number;
  nombres: string;
  cmp: string;
  especialidad: { id: number; nombre: string };
}

export interface Paciente {
  id: number;
  dni: string;
  nombres: string;
  telefono?: string | null;
  correo?: string | null;
}

export interface PacienteRequest {
  id?: number | null;
  dni: string;
  nombres: string;
  telefono: string;
  correo: string;
}

export interface CitaRequest {
  id?: number | null;
  pacienteId: number | null;
  medicoId: number | null;
  fecha: string;
  hora: string;
  estado: string;
  motivo: string;
}
