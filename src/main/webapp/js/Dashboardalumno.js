/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */
// ══════════════════════════════════════════════════════
//  dashboardAlumno.js — IronCore
// ══════════════════════════════════════════════════════

// ── INICIALIZACIÓN ──────────────────────────────────────

$(document).ready(function () {
    iniciarDashboard();
});

function iniciarDashboard() {
    mostrarFechaHoy();
    cargarInscripcionesDash();
    cargarAsistenciasDash();
    cargarPagosDash();
}

// ── FECHA Y BIENVENIDA ──────────────────────────────────

function mostrarFechaHoy() {
    const hoy = new Date();
    const opciones = { weekday: 'long', year: 'numeric', month: 'long', day: 'numeric' };
    const fechaStr = hoy.toLocaleDateString('es-ES', opciones);
    // Capitalizar primera letra
    const fechaCap = fechaStr.charAt(0).toUpperCase() + fechaStr.slice(1);
    $("#welcomeFecha").text("Hoy es " + fechaCap);
}

// ── STAT: DÍAS COMO MIEMBRO (genérico por ahora) ───────
function calcularDiasMiembro(fechaRegistro) {
    if (!fechaRegistro) return 0;
    const inicio = new Date(fechaRegistro);
    const hoy = new Date();
    const diff = Math.floor((hoy - inicio) / (1000 * 60 * 60 * 24));
    return diff >= 0 ? diff : 0;
}

// ── INSCRIPCIONES ───────────────────────────────────────

function cargarInscripcionesDash() {
    fetch("InscripcionServlet")
        .then(res => res.json())
        .then(data => {
            const activas = data.filter(i => i.estado === true);
            $("#statInscripciones").text(activas.length);
            pintarInscripcionesDash(activas);
            llenarComboInscripciones(activas);
        })
        .catch(() => {
            $("#tablaInscripciones").html(emptyState("ti-clipboard-off", "No se pudieron cargar las inscripciones"));
            $("#statInscripciones").text("—");
        });
}

function pintarInscripcionesDash(lista) {
    if (lista.length === 0) {
        $("#tablaInscripciones").html(emptyState("ti-clipboard-x", "No tienes inscripciones activas"));
        return;
    }
    let html = `
    <table class="ds-table">
        <thead><tr>
            <th>Servicio</th>
            <th>Fecha</th>
            <th>Estado</th>
        </tr></thead>
        <tbody>`;
    lista.forEach(i => {
        html += `
        <tr>
            <td>${i.servicio ?? "—"}</td>
            <td>${i.fechaInscripcion ?? "—"}</td>
            <td><span class="badge badge-activo">Activo</span></td>
        </tr>`;
    });
    html += `</tbody></table>`;
    $("#tablaInscripciones").html(html);
}

function llenarComboInscripciones(lista) {
    const $sel = $("#pagoIdInscripcion");
    $sel.empty().append(`<option value="">Seleccione una inscripción</option>`);
    lista.forEach(i => {
        $sel.append(`<option value="${i.idInscripcion}">${i.servicio} (${i.fechaInscripcion})</option>`);
    });
}

// ── ASISTENCIAS ─────────────────────────────────────────

function cargarAsistenciasDash() {
    fetch("AtencionServlet")
        .then(res => res.json())
        .then(data => {
            // Contar asistencias del mes actual
            const ahora = new Date();
            const esteMes = data.filter(a => {
                const f = new Date(a.fecha);
                return f.getMonth() === ahora.getMonth() && f.getFullYear() === ahora.getFullYear();
            });
            $("#statAsistencias").text(esteMes.length);

            // Mostrar las 5 más recientes
            const recientes = data.slice(0, 5);
            pintarAsistenciasDash(recientes);
        })
        .catch(() => {
            $("#tablaAsistencias").html(emptyState("ti-calendar-off", "No se pudieron cargar las asistencias"));
            $("#statAsistencias").text("—");
        });
}

function pintarAsistenciasDash(lista) {
    if (lista.length === 0) {
        $("#tablaAsistencias").html(emptyState("ti-calendar-x", "Sin asistencias registradas"));
        return;
    }
    let html = `
    <table class="ds-table">
        <thead><tr>
            <th>Fecha</th>
            <th>Servicio</th>
            <th>Estado</th>
        </tr></thead>
        <tbody>`;
    lista.forEach(a => {
        const badgeClass = a.estado === "Presente" ? "badge-presente"
                         : a.estado === "Ausente"  ? "badge-ausente"
                         : "badge-pendiente";
        html += `
        <tr>
            <td>${a.fecha ?? "—"}</td>
            <td>${a.servicio ?? "—"}</td>
            <td><span class="badge ${badgeClass}">${a.estado ?? "—"}</span></td>
        </tr>`;
    });
    html += `</tbody></table>`;
    $("#tablaAsistencias").html(html);
}

// ── PAGOS ───────────────────────────────────────────────

function cargarPagosDash() {
    fetch("PagoServlet")
        .then(res => res.json())
        .then(data => {
            const pendientes = data.filter(p => p.estado === "Pendiente" || p.estado === false);
            $("#statPagos").text(pendientes.length);

            const recientes = data.slice(0, 5);
            pintarPagosDash(recientes);
        })
        .catch(() => {
            $("#tablaPagos").html(emptyState("ti-receipt-off", "No se pudieron cargar los pagos"));
            $("#statPagos").text("—");
        });
}

function pintarPagosDash(lista) {
    if (lista.length === 0) {
        $("#tablaPagos").html(emptyState("ti-receipt-2", "Sin pagos registrados"));
        return;
    }
    let html = `
    <table class="ds-table">
        <thead><tr>
            <th>Fecha</th>
            <th>Monto</th>
            <th>Estado</th>
        </tr></thead>
        <tbody>`;
    lista.forEach(p => {
        const pagado = p.estado === "Pagado" || p.estado === true;
        const badgeClass = pagado ? "badge-pagado" : "badge-pendiente";
        const badgeText  = pagado ? "Pagado" : "Pendiente";
        html += `
        <tr>
            <td>${p.fecha ?? p.fechaPago ?? "—"}</td>
            <td>$${parseFloat(p.monto ?? 0).toFixed(2)}</td>
            <td><span class="badge ${badgeClass}">${badgeText}</span></td>
        </tr>`;
    });
    html += `</tbody></table>`;
    $("#tablaPagos").html(html);
}

// ── MARCAR ASISTENCIA ───────────────────────────────────

let asistenciaMarcada = false;

$("#btnMarcarAsistencia").on("click", function () {
    if (asistenciaMarcada) return;

    const hoy = new Date().toISOString().split("T")[0];

    // Aquí deberías enviar al servlet correspondiente.
    // Por ahora enviamos al AtencionServlet con POST.
    fetch("AtencionServlet", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ fecha: hoy, estado: "Presente" })
    })
    .then(res => res.json())
    .then(data => {
        asistenciaMarcada = true;
        $("#btnMarcarAsistencia")
            .html('<i class="ti ti-check"></i> Asistencia marcada')
            .addClass("marcada")
            .prop("disabled", true);
        cargarAsistenciasDash();
    })
    .catch(() => {
        // Aun si falla el servidor, marcar visualmente para demo
        asistenciaMarcada = true;
        $("#btnMarcarAsistencia")
            .html('<i class="ti ti-check"></i> Asistencia marcada')
            .addClass("marcada")
            .prop("disabled", true);
    });
});

// ── OVERLAY PAGO ────────────────────────────────────────

$("#btnAbrirPago").on("click", function () {
    $("#overlayPago").css("display", "flex");
});

$("#btnCerrarPago").on("click", function () {
    cerrarPago();
});

$("#overlayPago").on("click", function (e) {
    if ($(e.target).is("#overlayPago")) cerrarPago();
});

function cerrarPago() {
    $("#overlayPago").hide();
    $("#formPago")[0].reset();
    $("#alertaPago").hide();
}

$("#formPago").on("submit", function (e) {
    e.preventDefault();

    const idInscripcion = $("#pagoIdInscripcion").val();
    const monto         = $("#pagoMonto").val();
    const metodo        = $("#pagoMetodo").val();

    if (!idInscripcion) {
        mostrarAlertaPago("Debes seleccionar una inscripción", false);
        return;
    }
    if (!monto || parseFloat(monto) <= 0) {
        mostrarAlertaPago("El monto debe ser mayor a 0", false);
        return;
    }

    const pago = {
        idInscripcion: parseInt(idInscripcion),
        monto:         parseFloat(monto),
        metodoPago:    metodo,
        fecha:         new Date().toISOString().split("T")[0]
    };

    fetch("PagoServlet", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(pago)
    })
    .then(res => res.json())
    .then(data => {
        if (data.mensaje && data.mensaje.toLowerCase().includes("correcto")) {
            cerrarPago();
            cargarPagosDash();
        } else {
            mostrarAlertaPago(data.mensaje ?? "Error al registrar el pago", false);
        }
    })
    .catch(() => mostrarAlertaPago("Ocurrió un error al registrar el pago", false));
});

function mostrarAlertaPago(msg, exito) {
    $("#alertaPago")
        .removeClass("alerta-exito alerta-error")
        .addClass(exito ? "alerta-exito" : "alerta-error")
        .show();
    $("#mensajeAlertaPago").text(msg);
}

// ── CONSULTAS RÁPIDAS ───────────────────────────────────

function verHorarios() {
    alert("Próximamente: Consulta de horarios disponibles.");
}

function verHistorialAsistencias() {
    window.location.href = APP_CONTEXT + "/vistas/alumno/MisAsistencias.jsp";
}

function verHistorialPagos() {
    window.location.href = APP_CONTEXT + "/vistas/alumno/MisPagos.jsp";
}

function verPerfil() {
    window.location.href = APP_CONTEXT + "/vistas/alumno/MiPerfil.jsp";
}

// ── HELPER: EMPTY STATE ─────────────────────────────────

function emptyState(icon, mensaje) {
    return `
    <div class="empty-state">
        <i class="ti ${icon}"></i>
        <p>${mensaje}</p>
    </div>`;
}


