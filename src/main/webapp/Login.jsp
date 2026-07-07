<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />

  <title>Perfect Body — Iniciar sesión</title>

  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/@tabler/icons-webfont@latest/dist/tabler-icons.min.css" />
  <link rel="stylesheet" href="${pageContext.request.contextPath}/estilo/estilo.css">
</head>

<body class="login-body">

  <div class="login-card">

    <div class="login-brand">
      <div class="login-logo">
        <i class="ti ti-barbell"></i>
      </div>

      <div class="login-name">Perfect Body</div>
      <div class="login-gym">Gimnasio</div>
      <div class="login-tagline">
        Sistema de gestión<br>para tu gimnasio
      </div>
    </div>

    <div class="login-form-wrap">

      <form class="login-form" action="${pageContext.request.contextPath}/LoginServlet" method="POST">

        <div class="login-title">Bienvenido</div>
        <div class="login-sub">Ingresá tus credenciales</div>

        <% if (request.getParameter("error") != null) { %>
          <div style="background:#f8d7da; color:#842029; padding:10px; border-radius:6px; margin-bottom:15px; font-size:14px; text-align:center; border:1px solid #f5c2c7;">
            <i class="ti ti-alert-triangle"></i>
            Credenciales de acceso incorrectas.
          </div>
        <% } %>

        <% if (request.getParameter("logout") != null) { %>
          <div style="background:#d1e7dd; color:#0f5132; padding:10px; border-radius:6px; margin-bottom:15px; font-size:14px; text-align:center; border:1px solid #badbcc;">
            <i class="ti ti-circle-check"></i>
            Sesión cerrada correctamente.
          </div>
        <% } %>

        <div class="login-group">
          <label class="login-label" for="usuario">Usuario</label>
          <div class="login-input-wrap">
            <i class="ti ti-user"></i>
            <input type="text"
                   id="usuario"
                   name="usuario"
                   placeholder="tu.usuario"
                   required
                   autocomplete="username" />
          </div>
        </div>

        <div class="login-group">
          <label class="login-label" for="password">Contraseña</label>
          <div class="login-input-wrap">
            <i class="ti ti-lock"></i>

            <input type="password"
                   id="password"
                   name="password"
                   placeholder="••••••••"
                   required
                   autocomplete="current-password" />

            <button class="login-eye"
                    type="button"
                    onclick="togglePass()"
                    aria-label="Mostrar contraseña">
              <i class="ti ti-eye" id="eyeIcon"></i>
            </button>
          </div>
        </div>

        <button class="login-btn" type="submit">
          <i class="ti ti-login"></i>
          Ingresar
        </button>

      </form>

    </div>

  </div>

  <script>
    function togglePass() {
      var password = document.getElementById('password');
      var icono = document.getElementById('eyeIcon');

      if (password.type === 'password') {
        password.type = 'text';
        icono.className = 'ti ti-eye-off';
      } else {
        password.type = 'password';
        icono.className = 'ti ti-eye';
      }
    }
  </script>

</body>
</html>