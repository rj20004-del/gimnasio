<%-- 
    Document   : FormPagos
    Created on : 7 may 2026, 22:32:15
    Author     : kikej
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<% request.setAttribute("activePage", "pagos"); %>

<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />

  <title>IronCore — Pagos</title>

  <script src="https://code.jquery.com/jquery-3.7.1.js"></script>

  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>

  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/@tabler/icons-webfont@latest/dist/tabler-icons.min.css" />
  <link rel="stylesheet" href="${pageContext.request.contextPath}/estilo/estilo.css">
</head>

<body>

  <%@ include file="../menu/FormMenu.jsp" %>

  <div id="mainContent">

    <div class="topbar">
      <div class="topbar-left">
        <div class="page-title">Pagos</div>
        <div class="page-sub">Historial de pagos registrados</div>
      </div>
    </div>

    <section class="content">

      <!-- FORMULARIO PARA REGISTRAR PAGO -->
      <div class="form-card mb-4">

        <div class="form-card-header">
          <div>
            <h3>Nuevo pago</h3>
            <p>Completa la información para registrar un pago.</p>
          </div>

          <div class="form-icon">
            <i class="ti ti-cash"></i>
          </div>
        </div>

        

        <div id="alertaPago" class="alerta-form" style="display:none;">
          <i class="ti ti-alert-triangle"></i>
          <span id="mensajeAlertaPago"></span>
        </div>

        <form id="formPago">

          <input type="hidden" id="idPago">

          <div class="form-grid">

            <div class="form-group-ic">
              <label>ID Inscripción</label>
              <div class="input-ic">
                <i class="ti ti-clipboard-list"></i>
                <input type="number" id="idInscripcion" placeholder="Ej: 1">
              </div>
            </div>

            <div class="form-group-ic">
              <label>Monto</label>
              <div class="input-ic">
                <i class="ti ti-cash"></i>
                <input type="number" id="monto" step="0.01" min="0" placeholder="Ej: 25.00">
              </div>
            </div>

            <div class="form-group-ic">
              <label>Fecha de pago</label>
              <div class="input-ic">
                <i class="ti ti-calendar"></i>
                <input type="date" id="fechaPago">
              </div>
            </div>

            <div class="form-group-ic">
              <label>Método de pago</label>
              <div class="input-ic">
                <i class="ti ti-credit-card"></i>
                <input type="text" id="metodoPago" placeholder="Ej: Efectivo, Tarjeta">
              </div>
            </div>

            <div class="form-group-ic">
              <label>Estado del pago</label>
              <div class="input-ic">
                <i class="ti ti-circle-check"></i>
                <select id="estadoPago">
                  <option value="true">Pagado</option>
                  <option value="false">Pendiente</option>
                </select>
              </div>
            </div>

          </div>

          <div class="form-actions">
            <button type="reset" class="btn-ic">
              <i class="ti ti-eraser"></i>
              Limpiar
            </button>

            <button type="submit" id="btnGuardarPago" class="btn-ic primary">
              <i class="ti ti-device-floppy"></i>
              Guardar pago
            </button>
          </div>

        </form>

      </div>

      <!-- TABLA DE PAGOS -->
      <div class="table-card">

        <div class="table-toolbar">
          <span class="table-toolbar-title">Lista de pagos</span>
        </div>

        <div id="listaPagos" class="lista-tabla">
          <div class="text-center p-3">
            Cargando pagos...
          </div>
        </div>

      </div>

    </section>

  </div>

  <script>
      window.APP_CONTEXT = "${pageContext.request.contextPath}";
      console.log("APP_CONTEXT:", window.APP_CONTEXT);
  </script>

  <script src="${pageContext.request.contextPath}/js/pago.js?v=<%= System.currentTimeMillis() %>"></script>

</body>
</html>