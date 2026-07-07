/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.ues.edu.controlador;

import com.ues.edu.Dao.ConsultaAlumnoDAO;
import com.ues.edu.modelo.Alumno;
import com.ues.edu.modelo.Inscripcion;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

/**
 *
 * @author MINEDUCYT
 */

@WebServlet(name = "ConsultaAlumnoServlet", urlPatterns = {"/ConsultaAlumnoServlet"})
public class ConsultaAlumnoServlet extends HttpServlet {

    private ConsultaAlumnoDAO dao = new ConsultaAlumnoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("application/json;charset=UTF-8");
        List<Alumno> lista = dao.obtenerCatalogoAlumnos();
        
        try (PrintWriter out = response.getWriter()) {
            StringBuilder json = new StringBuilder();
            json.append("[");
            
            for (int i = 0; i < lista.size(); i++) {
                Alumno a = lista.get(i);
                
                // Procesar relaciones de Usuario y Rol
                String correo = (a.getUsuario() != null) ? a.getUsuario().getCorreo() : "Sin Cuenta";
                String rol = (a.getUsuario() != null && a.getUsuario().getRol() != null) 
                        ? a.getUsuario().getRol().getNombreRol(): "Ninguno";
                
                // Procesar total de inscripciones activas
                long activas = 0;
                if (a.getInscripciones() != null) {
                    activas = a.getInscripciones().stream().filter(Inscripcion::isEstado).count();
                }

                json.append("{");
                json.append("\"id\":").append(a.getIdAlumno()).append(",");
                json.append("\"nombre\":\"").append(a.getNombre().replace("\"", "\\\"")).append("\",");
                json.append("\"apellido\":\"").append(a.getApellido().replace("\"", "\\\"")).append("\",");
                json.append("\"telefono\":\"").append(a.getTelefono() != null ? a.getTelefono() : "").append("\",");
                json.append("\"direccion\":\"").append(a.getDireccion() != null ? a.getDireccion().replace("\"", "\\\"") : "").append("\",");
                json.append("\"fecha\":\"").append(a.getFechaRegistro() != null ? a.getFechaRegistro().toString() : "").append("\",");
                json.append("\"correo\":\"").append(correo).append("\",");
                json.append("\"rol\":\"").append(rol).append("\",");
                json.append("\"inscripcionesActivas\":").append(activas).append(",");
                json.append("\"estado\":").append(a.isEstado());
                json.append("}");
                
                if (i < lista.size() - 1) {
                    json.append(",");
                }
            }
            
            json.append("]");
            out.print(json.toString());
            out.flush();
        }
    }
}