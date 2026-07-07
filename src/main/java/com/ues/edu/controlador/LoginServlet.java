package com.ues.edu.controlador;

import com.ues.edu.modelo.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.text.Normalizer;
import java.util.List;

@WebServlet(name = "LoginServlet", urlPatterns = {"/LoginServlet"})
public class LoginServlet extends HttpServlet {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("proyecto");

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/Login.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        /*
         * Esto permite que funcione aunque tu input se llame "usuario"
         * o aunque después lo cambies a "correo".
         */
        String correo = request.getParameter("correo");

        if (correo == null) {
            correo = request.getParameter("usuario");
        }

        String clave = request.getParameter("password");

        if (correo == null || clave == null || correo.trim().isEmpty() || clave.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/Login.jsp?error=1");
            return;
        }

        EntityManager em = emf.createEntityManager();

        try {
            List<Usuario> usuarios = em.createQuery(
                    "SELECT u FROM Usuario u JOIN FETCH u.rol " +
                    "WHERE u.correo = :correo " +
                    "AND u.clave = :clave " +
                    "AND u.estado = true",
                    Usuario.class
            )
            .setParameter("correo", correo.trim())
            .setParameter("clave", clave.trim())
            .setMaxResults(1)
            .getResultList();

            if (usuarios.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/Login.jsp?error=1");
                return;
            }

            Usuario usuario = usuarios.get(0);

            String nombreUsuario = usuario.getNombre();
            String rolUsuario = usuario.getRol().getNombreRol();

            String rolNormalizado = normalizarRol(rolUsuario);

            HttpSession session = request.getSession(true);
            session.setAttribute("usuarioLogueado", nombreUsuario);
            session.setAttribute("rolLogueado", rolNormalizado);
            session.setAttribute("idUsuarioLogueado", usuario.getIdUsuario());

            if ("alumno".equals(rolNormalizado)) {
                response.sendRedirect(request.getContextPath() + "/FormAsistencias.jsp");

            } else if ("recepcionista".equals(rolNormalizado)) {
                response.sendRedirect(request.getContextPath() + "/FormAlumnos.jsp");

            } else if ("administrador".equals(rolNormalizado)) {
                response.sendRedirect(request.getContextPath() + "/FormAlumnos.jsp");

            } else {
                response.sendRedirect(request.getContextPath() + "/FormAlumnos.jsp");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/Login.jsp?error=1");

        } finally {
            em.close();
        }
    }

    private String normalizarRol(String rol) {
        if (rol == null) {
            return "";
        }

        String texto = rol.trim().toLowerCase();

        texto = Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");

        if (texto.contains("admin")) {
            return "administrador";
        }

        if (texto.contains("recep")) {
            return "recepcionista";
        }

        if (texto.contains("alumno")) {
            return "alumno";
        }

        return texto;
    }
}