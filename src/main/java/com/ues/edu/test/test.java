/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.ues.edu.test;

import com.ues.edu.modelo.Alumno;
import com.ues.edu.modelo.Asistencia;
import com.ues.edu.modelo.Atencion;
import com.ues.edu.modelo.Comprobante;
import com.ues.edu.modelo.Inscripcion;
import com.ues.edu.modelo.Pago;
import com.ues.edu.modelo.Rol;
import com.ues.edu.modelo.Servicio;
import com.ues.edu.modelo.Usuario;
import com.ues.edu.modelo.Personal;
import com.ues.edu.modelo.ClaseHorario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class test {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("proyecto");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            // ── ROLES (Los 3 autorizados en el sistema) ────────────────────
            Rol r1 = new Rol();
            r1.setNombreRol("Administrador");
            r1.setDescripcion("Acceso total al sistema y configuraciones globales");
            r1.setEstado(true);
            em.persist(r1);

            Rol r2 = new Rol();
            r2.setNombreRol("Recepcionista");
            r2.setDescripcion("Gestión de inscripciones, control de accesos y caja");
            r2.setEstado(true);
            em.persist(r2);

            Rol r3 = new Rol();
            r3.setNombreRol("Alumno");
            r3.setDescripcion("Acceso a perfil personal, marcaje de asistencia y mis pagos");
            r3.setEstado(true);
            em.persist(r3);

            // ── USUARIOS ─────────────────────────────────────────────────────
            Usuario u1 = new Usuario();
            u1.setNombre("Carlos Monterrosa"); // El administrador global
            u1.setCorreo("admin@gimnasio.com");
            u1.setClave("clave123");
            u1.setEstado(true);
            u1.setRol(r1);
            em.persist(u1);

            Usuario u2 = new Usuario();
            u2.setNombre("María López"); // La recepcionista de la entrada
            u2.setCorreo("recep@gimnasio.com");
            u2.setClave("clave123");
            u2.setEstado(true);
            u2.setRol(r2);
            em.persist(u2);

            // Cuentas de los Instructores/Profesores
            Usuario uInst1 = new Usuario();
            uInst1.setNombre("Gerson Melara");
            uInst1.setCorreo("gerson.melara@gimnasio.com");
            uInst1.setClave("clave123");
            uInst1.setEstado(true);
            uInst1.setRol(r2); // Pueden tener rol administrativo/recep en sistema si asisten ahí
            em.persist(uInst1);

            Usuario uInst2 = new Usuario();
            uInst2.setNombre("Xenia Palacios");
            uInst2.setCorreo("xenia.palacios@gimnasio.com");
            uInst2.setClave("clave123");
            uInst2.setEstado(true);
            uInst2.setRol(r2);
            em.persist(uInst2);

            // Usuarios vinculados directamente a sus perfiles de Alumnos
            Usuario u3 = new Usuario();
            u3.setNombre("Diego Pérez");
            u3.setCorreo("diego@gimnasio.com");
            u3.setClave("clave123");
            u3.setEstado(true);
            u3.setRol(r3);
            em.persist(u3);

            Usuario u4 = new Usuario();
            u4.setNombre("Sofía García");
            u4.setCorreo("sofia@gimnasio.com");
            u4.setClave("clave123");
            u4.setEstado(true);
            u4.setRol(r3);
            em.persist(u4);

            Usuario u5 = new Usuario();
            u5.setNombre("Luis Ramírez");
            u5.setCorreo("luis@gimnasio.com");
            u5.setClave("clave123");
            u5.setEstado(true);
            u5.setRol(r3);
            em.persist(u5);

            Usuario u6 = new Usuario();
            u6.setNombre("Valeria Morales");
            u6.setCorreo("valeria@gimnasio.com");
            u6.setClave("clave123");
            u6.setEstado(true);
            u6.setRol(r3);
            em.persist(u6);

            Usuario u7 = new Usuario();
            u7.setNombre("Andrés Torres");
            u7.setCorreo("andres@gimnasio.com");
            u7.setClave("clave123");
            u7.setEstado(false); // INACTIVO
            u7.setRol(r3);
            em.persist(u7);

            Usuario u8 = new Usuario();
            u8.setNombre("Camila Vásquez");
            u8.setCorreo("camila@gimnasio.com");
            u8.setClave("clave123");
            u8.setEstado(true);
            u8.setRol(r3);
            em.persist(u8);

            // ── PERSONAL (Los profesores e instructores del Gym) ──────────────
            Personal p1 = new Personal();
            p1.setNombre("Gerson");
            p1.setApellido("Melara");
            p1.setEspecialidad("Instructor de Spinning y Funcionales");
            p1.setTelefono("7123-4567");
            p1.setFechaContratacion(LocalDate.of(2023, 5, 15));
            p1.setEstado(true);
            p1.setUsuario(uInst1);
            em.persist(p1);

            Personal p2 = new Personal();
            p2.setNombre("Xenia");
            p2.setApellido("Palacios");
            p2.setEspecialidad("Instructora Certificada de Yoga y Pilates");
            p2.setTelefono("7564-8912");
            p2.setFechaContratacion(LocalDate.of(2024, 2, 1));
            p2.setEstado(true);
            p2.setUsuario(uInst2);
            em.persist(p2);

            Personal p3 = new Personal(); // Profesor externo por servicios, sin usuario de acceso
            p3.setNombre("Nelson");
            p3.setApellido("Chavarría");
            p3.setEspecialidad("Entrenador Personal y Fisicoculturismo");
            p3.setTelefono("6012-3456");
            p3.setFechaContratacion(LocalDate.of(2022, 10, 10));
            p3.setEstado(true);
            p3.setUsuario(null);
            em.persist(p3);

            // ── SERVICIOS (Asociados a su respectivo Instructor) ──────────────
            Servicio s1 = new Servicio();
            s1.setNombreServicio("Membresía Mensual");
            s1.setDescripcion("Acceso ilimitado al área de pesas libres");
            s1.setEstado(true);
            s1.setPrecio(new BigDecimal("25.00"));
            s1.setInstructor(p3); // Coordinado por Nelson
            em.persist(s1);

            Servicio s2 = new Servicio();
            s2.setNombreServicio("Membresía Trimestral");
            s2.setDescripcion("Acceso ilimitado por tres meses a pesas");
            s2.setEstado(true);
            s2.setPrecio(new BigDecimal("65.00"));
            s2.setInstructor(p3);
            em.persist(s2);

            Servicio s3 = new Servicio();
            s3.setNombreServicio("Clase de Spinning");
            s3.setDescripcion("Sesión grupal de ciclismo indoor de alta intensidad");
            s3.setEstado(true);
            s3.setPrecio(new BigDecimal("8.00"));
            s3.setInstructor(p1); // Gerson es el experto en Spinning
            em.persist(s3);

            Servicio s4 = new Servicio();
            s4.setNombreServicio("Entrenamiento Personal");
            s4.setDescripcion("Sesión individualizada con planificación de rutina");
            s4.setEstado(true);
            s4.setPrecio(new BigDecimal("20.00"));
            s4.setInstructor(p3); // Nelson da los entrenos personales
            em.persist(s4);

            Servicio s5 = new Servicio();
            s5.setNombreServicio("Clase de Yoga");
            s5.setDescripcion("Sesión de relajación, flexibilidad y control mental");
            s5.setEstado(true);
            s5.setPrecio(new BigDecimal("7.00"));
            s5.setInstructor(p2); // Xenia dicta las clases de Yoga
            em.persist(s5);

            Servicio s6 = new Servicio();
            s6.setNombreServicio("Sauna y Spa");
            s6.setDescripcion("Acceso terapéutico al área de relajación");
            s6.setEstado(true);
            s6.setPrecio(new BigDecimal("12.00"));
            s6.setInstructor(null); // Servicio automatizado de planta, sin instructor fijo
            em.persist(s6);

            // ── CLASES Y HORARIOS (La agenda semanal del Gym) ─────────────────
            ClaseHorario ch1 = new ClaseHorario();
            ch1.setServicio(s3); // Spinning
            ch1.setDiaSemana("Lunes");
            ch1.setHoraInicio(LocalTime.of(6, 0));
            ch1.setHoraFin(LocalTime.of(7, 0));
            ch1.setCupoMaximo(15);
            em.persist(ch1);

            ClaseHorario ch2 = new ClaseHorario();
            ch2.setServicio(s3); // Spinning en la tarde
            ch2.setDiaSemana("Miércoles");
            ch2.setHoraInicio(LocalTime.of(18, 30));
            ch2.setHoraFin(LocalTime.of(19, 30));
            ch2.setCupoMaximo(15);
            em.persist(ch2);

            ClaseHorario ch3 = new ClaseHorario();
            ch3.setServicio(s5); // Yoga
            ch3.setDiaSemana("Martes");
            ch3.setHoraInicio(LocalTime.of(8, 0));
            ch3.setHoraFin(LocalTime.of(9, 15));
            ch3.setCupoMaximo(20);
            em.persist(ch3);

            ClaseHorario ch4 = new ClaseHorario();
            ch4.setServicio(s1); // Bloque de pesas guiadas (Membresía)
            ch4.setDiaSemana("Viernes");
            ch4.setHoraInicio(LocalTime.of(14, 0));
            ch4.setHoraFin(LocalTime.of(16, 0));
            ch4.setCupoMaximo(30);
            em.persist(ch4);

            // ── ALUMNOS (Mapeados 1:1 con sus cuentas) ────────────────────────
            Alumno a1 = new Alumno();
            a1.setNombre("Diego");
            a1.setApellido("Pérez");
            a1.setTelefono("7001-1234");
            a1.setDireccion("Colonia Escalón, San Salvador");
            a1.setEstado(true);
            a1.setFechaRegistro(LocalDate.of(2024, 1, 10));
            a1.setUsuario(u3);
            em.persist(a1);

            Alumno a2 = new Alumno();
            a2.setNombre("Sofía");
            a2.setApellido("García");
            a2.setTelefono("7002-2345");
            a2.setDireccion("Residencial Santa Elena, Antiguo Cuscatlán");
            a2.setEstado(true);
            a2.setFechaRegistro(LocalDate.of(2024, 2, 15));
            a2.setUsuario(u4);
            em.persist(a2);

            Alumno a3 = new Alumno();
            a3.setNombre("Luis");
            a3.setApellido("Ramírez");
            a3.setTelefono("7003-3456");
            a3.setDireccion("Barrio El Centro, San Vicente");
            a3.setEstado(true);
            a3.setFechaRegistro(LocalDate.of(2024, 3, 20));
            a3.setUsuario(u5);
            em.persist(a3);

            Alumno a4 = new Alumno();
            a4.setNombre("Valeria");
            a4.setApellido("Morales");
            a4.setTelefono("7004-4567");
            a4.setDireccion("Ciudad Merliot, Santa Tecla");
            a4.setEstado(true);
            a4.setFechaRegistro(LocalDate.of(2024, 4, 5));
            a4.setUsuario(u6);
            em.persist(a4);

            Alumno a5 = new Alumno();
            a5.setNombre("Andrés");
            a5.setApellido("Torres");
            a5.setTelefono("7005-5678");
            a5.setDireccion("Colonia San Benito, San Salvador");
            a5.setEstado(false); // INACTIVO
            a5.setFechaRegistro(LocalDate.of(2024, 5, 1));
            a5.setUsuario(u7);
            em.persist(a5);

            Alumno a6 = new Alumno();
            a6.setNombre("Camila");
            a6.setApellido("Vásquez");
            a6.setTelefono("7006-6789");
            a6.setDireccion("Soyapango, San Salvador");
            a6.setEstado(true);
            a6.setFechaRegistro(LocalDate.of(2024, 6, 18));
            a6.setUsuario(u8);
            em.persist(a6);

            // ── INSCRIPCIONES ────────────────────────────────────────────────
            Inscripcion i1 = new Inscripcion();
            i1.setEstado(true);
            i1.setFechaInscripcion(LocalDate.of(2024, 1, 11));
            i1.setAlumno(a1);
            i1.setServicio(s1);
            em.persist(i1);

            Inscripcion i2 = new Inscripcion();
            i2.setEstado(true);
            i2.setFechaInscripcion(LocalDate.of(2024, 2, 16));
            i2.setAlumno(a2);
            i2.setServicio(s2);
            em.persist(i2);

            Inscripcion i3 = new Inscripcion();
            i3.setEstado(true);
            i3.setFechaInscripcion(LocalDate.of(2024, 3, 21));
            i3.setAlumno(a3);
            i3.setServicio(s3);
            em.persist(i3);

            Inscripcion i4 = new Inscripcion();
            i4.setEstado(true);
            i4.setFechaInscripcion(LocalDate.of(2024, 4, 6));
            i4.setAlumno(a4);
            i4.setServicio(s1);
            em.persist(i4);

            Inscripcion i5 = new Inscripcion();
            i5.setEstado(false); // INACTIVA
            i5.setFechaInscripcion(LocalDate.of(2024, 5, 2));
            i5.setAlumno(a5);
            i5.setServicio(s4);
            em.persist(i5);

            Inscripcion i6 = new Inscripcion();
            i6.setEstado(true);
            i6.setFechaInscripcion(LocalDate.of(2024, 6, 19));
            i6.setAlumno(a6);
            i6.setServicio(s2);
            em.persist(i6);

            // ── PAGOS ────────────────────────────────────────────────────────
            Pago pg1 = new Pago();
            pg1.setEstadoPago(true); // PAGADO
            pg1.setFechaPago(LocalDate.of(2024, 1, 11));
            pg1.setMetodoPago("Efectivo");
            pg1.setMonto(new BigDecimal("25.00"));
            pg1.setInscripcion(i1);
            em.persist(pg1);

            Pago pg2 = new Pago();
            pg2.setEstadoPago(true);
            pg2.setFechaPago(LocalDate.of(2024, 2, 16));
            pg2.setMetodoPago("Tarjeta");
            pg2.setMonto(new BigDecimal("65.00"));
            pg2.setInscripcion(i2);
            em.persist(pg2);

            Pago pg3 = new Pago();
            pg3.setEstadoPago(true);
            pg3.setFechaPago(LocalDate.of(2024, 3, 21));
            pg3.setMetodoPago("Transferencia");
            pg3.setMonto(new BigDecimal("8.00"));
            pg3.setInscripcion(i3);
            em.persist(pg3);

            Pago pg4 = new Pago();
            pg4.setEstadoPago(true);
            pg4.setFechaPago(LocalDate.of(2024, 4, 6));
            pg4.setMetodoPago("Efectivo");
            pg4.setMonto(new BigDecimal("25.00"));
            pg4.setInscripcion(i4);
            em.persist(pg4);

            // ── COMPROBANTES ─────────────────────────────────────────────────
            Comprobante c1 = new Comprobante();
            c1.setNumeroComprobante("COMP-2024-001");
            c1.setFechaEmision(LocalDate.of(2024, 1, 11));
            c1.setTotal(new BigDecimal("25.00"));
            c1.setPago(pg1);
            em.persist(c1);

            Comprobante c2 = new Comprobante();
            c2.setNumeroComprobante("COMP-2024-002");
            c2.setFechaEmision(LocalDate.of(2024, 2, 16));
            c2.setTotal(new BigDecimal("65.00"));
            c2.setPago(pg2);
            em.persist(c2);

            Comprobante c3 = new Comprobante();
            c3.setNumeroComprobante("COMP-2024-003");
            c3.setFechaEmision(LocalDate.of(2024, 3, 21));
            c3.setTotal(new BigDecimal("8.00"));
            c3.setPago(pg3);
            em.persist(c3);

            Comprobante c4 = new Comprobante();
            c4.setNumeroComprobante("COMP-2024-004");
            c4.setFechaEmision(LocalDate.of(2024, 4, 6));
            c4.setTotal(new BigDecimal("25.00"));
            c4.setPago(pg4);
            em.persist(c4);

            // ── ASISTENCIAS (Asignando el servicio requerido por la validación) ──
            Asistencia as1 = new Asistencia();
            as1.setFechaAsistencia(LocalDate.of(2024, 7, 1));
            as1.setHoraEntrada(LocalTime.of(6, 30));
            as1.setHoraSalida(LocalTime.of(8, 0));
            as1.setAlumno(a1);
            as1.setPago(pg1);
            as1.setServicio(s3); // ← Asignamos la Clase de Spinning
            as1.setClaseHorario(ch1); 
            em.persist(as1);

            Asistencia as2 = new Asistencia();
            as2.setFechaAsistencia(LocalDate.of(2024, 7, 2));
            as2.setHoraEntrada(LocalTime.of(7, 0));
            as2.setHoraSalida(LocalTime.of(9, 0));
            as2.setAlumno(a2);
            as2.setPago(pg2);
            as2.setServicio(s1); // ← Asignamos la Membresía Mensual (Pesas)
            as2.setClaseHorario(ch4); 
            em.persist(as2);

            Asistencia as3 = new Asistencia();
            as3.setFechaAsistencia(LocalDate.of(2024, 7, 3));
            as3.setHoraEntrada(LocalTime.of(18, 40));
            as3.setHoraSalida(LocalTime.of(19, 30));
            as3.setAlumno(a3);
            as3.setPago(pg3);
            as3.setServicio(s3); // ← Asignamos el Spinning de la tarde
            as3.setClaseHorario(ch2); 
            em.persist(as3);

            // ── ATENCIONES (Asignando el usuario que registra, requerido por validación) ──
            Atencion at1 = new Atencion();
            at1.setDescripcion("Evaluación de pliegues grasos y masa muscular magra.");
            at1.setFechaAtencion(LocalDate.of(2024, 7, 1));
            at1.setTipoAtencion("Evaluacion");
            at1.setAlumno(a1);
            at1.setInscripcion(i1);
            at1.setPersonal(p3); // Nelson hace la evaluación de pesas
            at1.setUsuario(u2);  // ← María López (Recepcionista) registra la atención en el sistema
            em.persist(at1);

            Atencion at2 = new Atencion();
            at2.setDescripcion("Inducción a las posturas básicas y control de respiración Pranayama.");
            at2.setFechaAtencion(LocalDate.of(2024, 7, 2));
            at2.setTipoAtencion("Seguimiento");
            at2.setAlumno(a2);
            at2.setInscripcion(i2);
            at2.setPersonal(p2); // Xenia (Profesora de Yoga) atiende
            at2.setUsuario(uInst2); // ← El mismo usuario de Xenia registra su actividad
            em.persist(at2);

            Atencion at3 = new Atencion();
            at3.setDescripcion("Prueba de resistencia cardiovascular sobre bicicleta estática.");
            at3.setFechaAtencion(LocalDate.of(2024, 7, 3));
            at3.setTipoAtencion("Medicion");
            at3.setAlumno(a3);
            at3.setInscripcion(i3);
            at3.setPersonal(p1); // Gerson (Profesor de Spinning) evalúa
            at3.setUsuario(uInst1); // ← El usuario de Gerson registra la medición
            em.persist(at3);

            em.getTransaction().commit();
            System.out.println("\n✅ Base de datos poblada con éxito. Lógica de negocio e instructores guardados correctamente.\n");

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
                System.err.println("↩ Transacción revertida por error.");
            }
            e.printStackTrace();
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
            if (emf != null && emf.isOpen()) {
                emf.close();
            }
            System.out.println("Recursos de JPA liberados.");
        }
    }
}