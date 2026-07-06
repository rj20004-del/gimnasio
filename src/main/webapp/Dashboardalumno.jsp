<%-- 
    Document   : Alumno
    Created on : 4 jul. 2026, 23:51:55
    Author     : MINEDUCYT
--%>

<%-- 
    Document   : DashboardAlumno
    Author     : kikej
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<% request.setAttribute("activePage", "dashboard"); %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>IronCore — Mi Panel</title>
  <script src="https://code.jquery.com/jquery-3.7.1.js"></script>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/@tabler/icons-webfont@latest/dist/tabler-icons.min.css" />
  <link rel="stylesheet" href="${pageContext.request.contextPath}/estilo/estilo.css">
  <style>
    /* ── LAYOUT DASHBOARD ── */
    .dash-content {
      flex: 1; padding: 24px 28px;
      overflow: auto;
      display: flex; flex-direction: column; gap: 20px;
    }

    /* ── BIENVENIDA ── */
    .welcome-banner {
      background: var(--blue);
      border-radius: var(--radius);
      padding: 22px 28px;
      display: flex; align-items: center; justify-content: space-between;
      gap: 16px;
    }
    .welcome-left { display: flex; align-items: center; gap: 16px; }
    .welcome-ava {
      width: 52px; height: 52px; min-width: 52px;
      border-radius: 50%;
      background: rgba(255,255,255,0.2);
      border: 2px solid rgba(255,255,255,0.35);
      display: flex; align-items: center; justify-content: center;
      font-size: 22px; font-weight: 700; color: #fff;
    }
    .welcome-text .wt-title {
      font-size: 16px; font-weight: 700; color: #fff;
      letter-spacing: -0.01em;
    }
    .welcome-text .wt-sub {
      font-size: 12px; color: rgba(255,255,255,0.65); margin-top: 2px;
    }
    .btn-marcar {
      display: inline-flex; align-items: center; gap: 8px;
      padding: 10px 20px; border-radius: var(--radius-sm);
      font-size: 13px; font-weight: 700;
      background: #fff; color: var(--blue);
      border: none; cursor: pointer;
      transition: transform 0.15s, box-shadow 0.15s;
      font-family: inherit;
      box-shadow: 0 2px 8px rgba(0,0,0,0.15);
    }
    .btn-marcar:hover { transform: translateY(-1px); box-shadow: 0 4px 14px rgba(0,0,0,0.2); }
    .btn-marcar:active { transform: scale(0.97); }
    .btn-marcar i { font-size: 16px; }
    .btn-marcar.marcada {
      background: var(--green);
      color: #fff;
      cursor: default;
    }

    /* ── STAT CARDS ── */
    .dash-stats {
      display: grid;
      grid-template-columns: repeat(4, 1fr);
      gap: 12px;
    }
    .dash-stat {
      background: var(--bg-card);
      border: 1px solid var(--border);
      border-radius: var(--radius);
      padding: 16px 18px;
      display: flex; align-items: center; gap: 14px;
    }
    .dash-stat-icon {
      width: 42px; height: 42px; min-width: 42px;
      border-radius: 12px;
      display: flex; align-items: center; justify-content: center;
      font-size: 20px;
    }
    .dash-stat-icon.blue  { background: var(--blue-dim);  color: var(--blue); }
    .dash-stat-icon.green { background: var(--green-dim); color: var(--green); }
    .dash-stat-icon.red   { background: var(--red-dim);   color: var(--red); }
    .dash-stat-icon.gold  { background: rgba(234,179,8,0.12); color: #ca8a04; }
    .dash-stat-info .ds-val {
      font-size: 22px; font-weight: 700; color: var(--text-white);
      letter-spacing: -0.02em; line-height: 1;
    }
    .dash-stat-info .ds-label {
      font-size: 11px; color: var(--text-dim); margin-top: 3px; font-weight: 500;
    }

    /* ── SECCIONES ── */
    .dash-row {
      display: grid;
      grid-template-columns: 1fr 1fr;
      gap: 16px;
    }
    .dash-section {
      background: var(--bg-card);
      border: 1px solid var(--border);
      border-radius: var(--radius);
      overflow: hidden;
    }
    .dash-section.full { grid-column: span 2; }
    .ds-header {
      display: flex; align-items: center; justify-content: space-between;
      padding: 14px 18px;
      border-bottom: 1px solid var(--border);
    }
    .ds-header-left { display: flex; align-items: center; gap: 9px; }
    .ds-header-left i { font-size: 17px; color: var(--blue); }
    .ds-header-left span {
      font-size: 13px; font-weight: 600; color: var(--text-white);
    }
    .ds-body { padding: 14px 18px; }

    /* ── TABLA INTERNA ── */
    .ds-table { width: 100%; border-collapse: collapse; font-size: 12px; }
    .ds-table th {
      font-size: 10px; font-weight: 600; color: var(--text-dim);
      text-transform: uppercase; letter-spacing: 0.09em;
      padding: 0 0 10px; border-bottom: 1px solid var(--border);
      text-align: left;
    }
    .ds-table td {
      padding: 10px 0;
      border-bottom: 1px solid var(--border-mid);
      color: var(--text-mid);
      vertical-align: middle;
    }
    .ds-table tr:last-child td { border-bottom: none; }
    .ds-table td:first-child { color: var(--text-white); font-weight: 500; }

    /* ── BADGES ── */
    .badge {
      font-size: 10px; font-weight: 600;
      padding: 3px 10px; border-radius: 20px;
      letter-spacing: 0.02em;
    }
    .badge-activo    { background: var(--green-dim); color: var(--green); }
    .badge-inactivo  { background: var(--red-dim);   color: var(--red); }
    .badge-presente  { background: var(--green-dim); color: var(--green); }
    .badge-ausente   { background: var(--red-dim);   color: var(--red); }
    .badge-pagado    { background: var(--green-dim); color: var(--green); }
    .badge-pendiente { background: rgba(234,179,8,0.12); color: #92400e; }

    /* ── CONSULTAS ── */
    .consulta-item {
      display: flex; align-items: flex-start; gap: 12px;
      padding: 12px 0;
      border-bottom: 1px solid var(--border-mid);
    }
    .consulta-item:last-child { border-bottom: none; padding-bottom: 0; }
    .consulta-icon {
      width: 34px; height: 34px; min-width: 34px;
      border-radius: 10px;
      background: var(--blue-dim); color: var(--blue);
      display: flex; align-items: center; justify-content: center;
      font-size: 16px;
    }
    .consulta-body .cb-title {
      font-size: 12px; font-weight: 600; color: var(--text-white);
    }
    .consulta-body .cb-desc {
      font-size: 11px; color: var(--text-dim); margin-top: 2px;
    }
    .btn-consulta {
      margin-left: auto; flex-shrink: 0;
      padding: 5px 12px; border-radius: 6px;
      font-size: 11px; font-weight: 600;
      border: 1px solid var(--border);
      background: var(--bg-app); color: var(--text-mid);
      cursor: pointer; font-family: inherit;
      transition: background 0.15s, color 0.15s, border-color 0.15s;
    }
    .btn-consulta:hover {
      background: var(--blue-dim); color: var(--blue);
      border-color: rgba(37,99,235,0.3);
    }

    /* ── PAGO OVERLAY ── */
    #overlayPago {
      display: none;
      position: fixed; inset: 0;
      background: rgba(0,0,0,0.6);
      z-index: 9999;
      align-items: center; justify-content: center;
    }
    #divPago {
      background: #fff;
      border-radius: 12px;
      padding: 2rem;
      width: 480px;
      max-width: 90vw;
      box-shadow: 0 20px 60px rgba(0,0,0,0.4);
    }

    /* ── EMPTY STATE ── */
    .empty-state {
      text-align: center; padding: 28px 0;
    }
    .empty-state i { font-size: 36px; color: var(--text-dim); }
    .empty-state p { font-size: 12px; color: var(--text-dim); margin-top: 8px; }

    @media (max-width: 900px) {
      .dash-stats { grid-template-columns: repeat(2,1fr); }
      .dash-row   { grid-template-columns: 1fr; }
      .dash-section.full { grid-column: span 1; }
      .welcome-banner { flex-direction: column; align-items: flex-start; }
    }
  </style>
</head>
<body>

  <%@ include file="../menu/FormMenu.jsp" %>

  <div id="mainContent">
    <div class="topbar">
      <div class="topbar-left">
        <div class="page-title">Mi Panel</div>
        <div class="page-sub">Bienvenido a IronCore Gimnasio</div>
      </div>
    </div>

    <div class="dash-content">

      <!-- ── BIENVENIDA ── -->
      <div class="welcome-banner">
        <div class="welcome-left">
          <div class="welcome-ava" id="avatarInicial">A</div>
          <div class="welcome-text">
            <div class="wt-title" id="welcomeNombre">Bienvenido, Alumno</div>
            <div class="wt-sub" id="welcomeFecha">Cargando información...</div>
          </div>
        </div>
        <button class="btn-marcar" id="btnMarcarAsistencia">
          <i class="ti ti-check"></i> Marcar asistencia
        </button>
      </div>

      <!-- ── STATS ── -->
      <div class="dash-stats">
        <div class="dash-stat">
          <div class="dash-stat-icon blue"><i class="ti ti-clipboard-list"></i></div>
          <div class="dash-stat-info">
            <div class="ds-val" id="statInscripciones">—</div>
            <div class="ds-label">Inscripciones activas</div>
          </div>
        </div>
        <div class="dash-stat">
          <div class="dash-stat-icon green"><i class="ti ti-calendar-check"></i></div>
          <div class="dash-stat-info">
            <div class="ds-val" id="statAsistencias">—</div>
            <div class="ds-label">Asistencias este mes</div>
          </div>
        </div>
        <div class="dash-stat">
          <div class="dash-stat-icon red"><i class="ti ti-wallet"></i></div>
          <div class="dash-stat-info">
            <div class="ds-val" id="statPagos">—</div>
            <div class="ds-label">Pagos pendientes</div>
          </div>
        </div>
        <div class="dash-stat">
          <div class="dash-stat-icon gold"><i class="ti ti-star"></i></div>
          <div class="dash-stat-info">
            <div class="ds-val" id="statDias">—</div>
            <div class="ds-label">Días como miembro</div>
          </div>
        </div>
      </div>

      <!-- ── FILA: INSCRIPCIONES + ASISTENCIAS ── -->
      <div class="dash-row">

        <!-- Inscripciones -->
        <div class="dash-section">
          <div class="ds-header">
            <div class="ds-header-left">
              <i class="ti ti-clipboard-list"></i>
              <span>Mis inscripciones</span>
            </div>
          </div>
          <div class="ds-body">
            <div id="tablaInscripciones">
              <div class="empty-state">
                <i class="ti ti-loader-2"></i>
                <p>Cargando...</p>
              </div>
            </div>
          </div>
        </div>

        <!-- Asistencias recientes -->
        <div class="dash-section">
          <div class="ds-header">
            <div class="ds-header-left">
              <i class="ti ti-calendar-stats"></i>
              <span>Asistencias recientes</span>
            </div>
          </div>
          <div class="ds-body">
            <div id="tablaAsistencias">
              <div class="empty-state">
                <i class="ti ti-loader-2"></i>
                <p>Cargando...</p>
              </div>
            </div>
          </div>
        </div>

      </div>

      <!-- ── FILA: PAGOS + CONSULTAS ── -->
      <div class="dash-row">

        <!-- Pagos -->
        <div class="dash-section">
          <div class="ds-header">
            <div class="ds-header-left">
              <i class="ti ti-receipt"></i>
              <span>Mis pagos</span>
            </div>
            <button class="btn-ic primary" id="btnAbrirPago" style="padding:5px 12px;font-size:11px;">
              <i class="ti ti-plus"></i> Registrar pago
            </button>
          </div>
          <div class="ds-body">
            <div id="tablaPagos">
              <div class="empty-state">
                <i class="ti ti-loader-2"></i>
                <p>Cargando...</p>
              </div>
            </div>
          </div>
        </div>

        <!-- Consultas / Accesos rápidos -->
        <div class="dash-section">
          <div class="ds-header">
            <div class="ds-header-left">
              <i class="ti ti-help-circle"></i>
              <span>Consultas rápidas</span>
            </div>
          </div>
          <div class="ds-body">

            <div class="consulta-item">
              <div class="consulta-icon"><i class="ti ti-calendar-event"></i></div>
              <div class="consulta-body">
                <div class="cb-title">Horarios disponibles</div>
                <div class="cb-desc">Consulta los horarios de tus servicios</div>
              </div>
              <button class="btn-consulta" onclick="verHorarios()">
                <i class="ti ti-arrow-right"></i> Ver
              </button>
            </div>

            <div class="consulta-item">
              <div class="consulta-icon" style="background:var(--green-dim);color:var(--green);">
                <i class="ti ti-activity"></i>
              </div>
              <div class="consulta-body">
                <div class="cb-title">Mi historial de asistencias</div>
                <div class="cb-desc">Revisa todas tus asistencias registradas</div>
              </div>
              <button class="btn-consulta" onclick="verHistorialAsistencias()">
                <i class="ti ti-arrow-right"></i> Ver
              </button>
            </div>

            <div class="consulta-item">
              <div class="consulta-icon" style="background:var(--red-dim);color:var(--red);">
                <i class="ti ti-file-invoice"></i>
              </div>
              <div class="consulta-body">
                <div class="cb-title">Historial de pagos</div>
                <div class="cb-desc">Consulta todos tus pagos realizados</div>
              </div>
              <button class="btn-consulta" onclick="verHistorialPagos()">
                <i class="ti ti-arrow-right"></i> Ver
              </button>
            </div>

            <div class="consulta-item">
              <div class="consulta-icon" style="background:rgba(234,179,8,0.12);color:#ca8a04;">
                <i class="ti ti-user-circle"></i>
              </div>
              <div class="consulta-body">
                <div class="cb-title">Mis datos personales</div>
                <div class="cb-desc">Revisa y actualiza tu información</div>
              </div>
              <button class="btn-consulta" onclick="verPerfil()">
                <i class="ti ti-arrow-right"></i> Ver
              </button>
            </div>

          </div>
        </div>

      </div>
    </div><!-- fin dash-content -->
  </div><!-- fin mainContent -->


  <!-- ── OVERLAY PAGO ── -->
  <div id="overlayPago">
    <div id="divPago">
      <div class="form-card-header">
        <div>
          <h3>Registrar pago</h3>
          <p>Completa la información de tu pago.</p>
        </div>
        <div class="form-icon"><i class="ti ti-receipt"></i></div>
      </div>
      <div id="alertaPago" class="alerta-form" style="display:none;">
        <i class="ti ti-alert-triangle"></i>
        <span id="mensajeAlertaPago"></span>
      </div>
      <form id="formPago">
        <div class="form-grid">
          <div class="form-group-ic full">
            <label>Inscripción</label>
            <div class="input-ic"><i class="ti ti-clipboard-list"></i>
              <select id="pagoIdInscripcion">
                <option value="">Seleccione una inscripción</option>
              </select>
            </div>
          </div>
          <div class="form-group-ic">
            <label>Monto ($)</label>
            <div class="input-ic"><i class="ti ti-currency-dollar"></i>
              <input type="number" id="pagoMonto" placeholder="0.00" min="0" step="0.01">
            </div>
          </div>
          <div class="form-group-ic">
            <label>Método de pago</label>
            <div class="input-ic"><i class="ti ti-credit-card"></i>
              <select id="pagoMetodo">
                <option value="efectivo">Efectivo</option>
                <option value="tarjeta">Tarjeta</option>
                <option value="transferencia">Transferencia</option>
              </select>
            </div>
          </div>
        </div>
        <div class="form-actions">
          <button type="button" class="btn-ic" id="btnCerrarPago">
            <i class="ti ti-x"></i> Cancelar
          </button>
          <button type="submit" class="btn-ic primary">
            <i class="ti ti-device-floppy"></i> Registrar pago
          </button>
        </div>
      </form>
    </div>
  </div>

  <script>
    window.APP_CONTEXT = "${pageContext.request.contextPath}";
  </script>
  <script src="${pageContext.request.contextPath}/js/dashboardAlumno.js"></script>

</body>
</html>
