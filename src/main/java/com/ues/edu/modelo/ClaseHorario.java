/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ues.edu.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalTime;
import java.util.List;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "clases_horarios")
public class ClaseHorario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_clase_horario")
    private Integer idClaseHorario;

    @NotNull(message = "El servicio base no puede ser nulo")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_servicio", nullable = false)
    private Servicio servicio;

    @NotBlank(message = "El día de la semana no puede estar vacío")
    @Column(name = "dia_semana", nullable = false, length = 15) // Ej: "Lunes", "Miércoles"
    private String diaSemana;

    @NotNull(message = "La hora de inicio no puede ser nula")
    @Column(name = "hora_inicio", nullable = false)
    private LocalTime horaInicio;

    @NotNull(message = "La hora de fin no puede ser nula")
    @Column(name = "hora_fin", nullable = false)
    private LocalTime horaFin;

    @Column(name = "cupo_maximo")
    private Integer cupoMaximo;

    // Relación bidireccional con las asistencias (para saber quién llegó a esta clase específica)
    @OneToMany(mappedBy = "claseHorario", fetch = FetchType.LAZY)
    private List<Asistencia> asistencias;
}
