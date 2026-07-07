/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ues.edu.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDate;
import java.util.List;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "personal")
public class Personal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_personal")
    private Integer idPersonal;

    // Vinculamos el empleado con sus credenciales de acceso
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", unique = true)
    private Usuario usuario;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @NotBlank(message = "El apellido no puede estar vacío")
    @Column(name = "apellido", nullable = false, length = 100)
    private String apellido;

    // AGREGAMOS LA ESPECIALIDAD DEL INSTRUCTOR/EMPLEADO
    @NotBlank(message = "La especialidad no puede estar vacía")
    @Column(name = "especialidad", nullable = false, length = 150)
    private String especialidad; // Lombok creará automáticamente setEspecialidad() y getEspecialidad()

    @Pattern(regexp = "^[0-9\\-+() ]{7,20}$", message = "Formato de teléfono inválido")
    @Column(name = "telefono", length = 20)
    private String telefono;

    @Column(name = "fecha_contratacion")
    @Temporal(TemporalType.DATE)
    private LocalDate fechaContratacion;

    @Column(name = "estado", nullable = false)
    private boolean estado = true;

    // Un profesor o entrenador puede estar a cargo de muchos servicios/clases
    @OneToMany(mappedBy = "instructor", fetch = FetchType.LAZY)
    private List<Servicio> serviciosACargo;

    // El personal de soporte/recepción es el que realmente brinda las atenciones
    @OneToMany(mappedBy = "personal", fetch = FetchType.LAZY)
    private List<Atencion> atencionesBrindadas;
    
}