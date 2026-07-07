package com.ues.edu.controlador;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(name = "LoginServlet", urlPatterns = {"/LoginServlet"})
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String txtUsuario = request.getParameter("usuario");
        String txtPass = request.getParameter("password");

        // Simulación de usuarios en memoria (sin Base de Datos)
        String nombreReal = null;
        String rolAsignado = null;

        if ("admin".equals(txtUsuario) && "123".equals(txtPass)) {
            nombreReal = "Carlos Administrador";
            rolAsignado = "administrador";
        } else if ("recep".equals(txtUsuario) && "123".equals(txtPass)) {
            nombreReal = "María Recepción";
            rolAsignado = "recepconista"; // Coincide con tu segundo IF
        } else if ("alumno".equals(txtUsuario) && "123".equals(txtPass)) {
            nombreReal = "Juan Alumno";
            rolAsignado = "alumno";
        }

        // Si las credenciales quemadas coinciden
        if (nombreReal != null && rolAsignado != null) {
            HttpSession session = request.getSession(true);
            session.setAttribute("usuarioLogueado", nombreReal);
            session.setAttribute("rolLogueado", rolAsignado);

            // Enrutamiento por rol
            if ("alumno".equals(rolAsignado)) {
                response.sendRedirect(request.getContextPath() + "/FormAsistencias.jsp");
            } else {
                response.sendRedirect(request.getContextPath() + "/FormAlumnos.jsp");
            }
        } else {
            // Si no coincide con ninguno, regresa al login con error
            response.sendRedirect(request.getContextPath() + "/Login.jsp?error=1");
        }
    }
}