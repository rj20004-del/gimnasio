<%-- 
    Document   : ConsultaAlumnoIncripconPagos
    Created on : 5 jul. 2026, 23:39:34
    Author     : MINEDUCYT
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<% request.setAttribute("activePage", "consultaAlumnos"); %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>IronCore — Consulta General de Alumnos</title>
  <script src="https://code.jquery.com/jquery-3.7.1.js"></script>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/@tabler/icons-webfont@latest/dist/tabler-icons.min.css" />
  <link rel="stylesheet" href="${pageContext.request.contextPath}/estilo/estilo.css">
</head>
<body>


  <div id="mainContent">
    <div class="topbar">
      <div class="topbar-left">
        <div class="page-title">Consulta de Alumnos</div>
        <div class="page-sub">Catálogo maestro y estado de cuentas del gimnasio</div>
      </div>
    </div>

    <div class="table-card">
      <div class="table-toolbar">
        <span class="table-toolbar-title">Alumnos, Credenciales y Planes</span>
      </div>
      
      <div id="tablaConsultaContainer" class="lista-tabla">
        <div class="text-center py-4">
          <div class="spinner-border text-primary" role="status">
            <span class="visually-hidden">Cargando registros...</span>
          </div>
        </div>
      </div>

      <div class="pagination-bar">
        <span class="pag-info" id="infoRegistros">Cargando información de alumnos...</span>
      </div>
    </div>
  </div>

  <script>
    window.APP_CONTEXT = "${pageContext.request.contextPath}";
  </script>
  <script src="${pageContext.request.contextPath}/js/consultaAlumno.js"></script>

</body>
</html>
