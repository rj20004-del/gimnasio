let editandoPago = false;

$(document).ready(function () {
    console.log("pago.js cargado correctamente");

    cargarPagos();

    $("#formPago").on("submit", function (e) {
        e.preventDefault();
        guardarPago();
    });

    $("#formPago").on("reset", function () {
        setTimeout(function () {
            limpiarFormularioPago();
            ocultarMensajePago();
            limpiarErroresPago();
        }, 50);
    });
});

function cargarPagos() {
    fetch(window.APP_CONTEXT + "/PagoServlet")
        .then(async res => {
            let texto = await res.text();

            console.log("STATUS PAGOS:", res.status);
            console.log("RESPUESTA PAGOS:", texto);

            if (!res.ok) {
                throw new Error("Error HTTP " + res.status);
            }

            return JSON.parse(texto);
        })
        .then(data => {
            if (Array.isArray(data)) {
                pintarTablaPagos(data);
            } else {
                $("#listaPagos").html(`
                    <div class="text-center p-3 text-danger">
                        ${data.mensaje ?? "Error al cargar pagos"}
                    </div>
                `);
            }
        })
        .catch(error => {
            console.error("Error al cargar pagos:", error);

            $("#listaPagos").html(`
                <div class="text-center p-3 text-danger">
                    Error al cargar pagos.
                </div>
            `);
        });
}

function pintarTablaPagos(lista) {
    let tabla = `
        <table class="table table-bordered table-striped table-hover">
            <thead class="table-dark">
                <tr>
                    <th>ID</th>
                    <th>ID Inscripción</th>
                    <th>Monto</th>
                    <th>Fecha</th>
                    <th>Método</th>
                    <th>Estado</th>
                    <th>Acciones</th>
                </tr>
            </thead>
            <tbody>
    `;

    if (!lista || lista.length === 0) {
        tabla += `
            <tr>
                <td colspan="7" class="text-center">
                    No hay pagos registrados.
                </td>
            </tr>
        `;
    } else {
        lista.forEach(pago => {
            let objetoPago = JSON.stringify(pago).replace(/'/g, "&#39;");

            tabla += `
                <tr>
                    <td>${pago.idPago}</td>
                    <td>${pago.idInscripcion ?? ""}</td>
                    <td>$${pago.monto}</td>
                    <td>${pago.fechaPago ?? ""}</td>
                    <td>${pago.metodoPago ?? ""}</td>
                    <td>
                        <span class="badge ${pago.estadoPago ? "bg-success" : "bg-warning text-dark"}">
                            ${pago.estadoPago ? "Pagado" : "Pendiente"}
                        </span>
                    </td>
                    <td>
                        <button type="button" class="btn btn-warning btn-sm" onclick='editarPago(${objetoPago})'>
                            <i class="ti ti-edit"></i> Editar
                        </button>

                        <button type="button" class="btn btn-danger btn-sm" onclick="eliminarPago(${pago.idPago})">
                            <i class="ti ti-trash"></i> Eliminar
                        </button>
                    </td>
                </tr>
            `;
        });
    }

    tabla += `
            </tbody>
        </table>
    `;

    $("#listaPagos").html(tabla);
}

function guardarPago() {
    ocultarMensajePago();
    limpiarErroresPago();

    if (condicionesPago() === false) {
        return;
    }

    let pago = {
        idInscripcion: parseInt($("#idInscripcion").val()),
        monto: parseFloat($("#monto").val()),
        fechaPago: $("#fechaPago").val(),
        metodoPago: $("#metodoPago").val().trim(),
        estadoPago: $("#estadoPago").val() === "true"
    };

    let metodo = "POST";

    if (editandoPago) {
        pago.idPago = parseInt($("#idPago").val());
        metodo = "PUT";
    }

    fetch(window.APP_CONTEXT + "/PagoServlet", {
        method: metodo,
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(pago)
    })
    .then(async res => {
        let texto = await res.text();

        console.log("STATUS GUARDAR PAGO:", res.status);
        console.log("RESPUESTA GUARDAR PAGO:", texto);

        if (!res.ok) {
            throw new Error("Error HTTP " + res.status);
        }

        return JSON.parse(texto);
    })
    .then(data => {
        if (
            data.mensaje === "Pago guardado correctamente" ||
            data.mensaje === "Pago actualizado correctamente"
        ) {
            mostrarExitoPago(data.mensaje);
            limpiarFormularioPago();
            cargarPagos();
        } else {
            mostrarFracasoPago(data.mensaje);
        }
    })
    .catch(error => {
        console.error("Error al guardar:", error);
        mostrarFracasoPago("Error al guardar pago.");
    });
}

function editarPago(pago) {
    editandoPago = true;

    $("#idPago").val(pago.idPago);
    $("#idInscripcion").val(pago.idInscripcion);
    $("#monto").val(pago.monto);
    $("#fechaPago").val(pago.fechaPago);
    $("#metodoPago").val(pago.metodoPago);
    $("#estadoPago").val(pago.estadoPago ? "true" : "false");

    $("#btnGuardarPago").html(`
        <i class="ti ti-device-floppy"></i>
        Actualizar pago
    `);

    window.scrollTo({
        top: 0,
        behavior: "smooth"
    });
}

function eliminarPago(idPago) {
    if (!confirm("¿Estás seguro de eliminar este pago?")) {
        return;
    }

    fetch(window.APP_CONTEXT + "/PagoServlet?idPago=" + idPago, {
        method: "DELETE"
    })
    .then(async res => {
        let texto = await res.text();

        console.log("STATUS ELIMINAR PAGO:", res.status);
        console.log("RESPUESTA ELIMINAR PAGO:", texto);

        if (!res.ok) {
            throw new Error("Error HTTP " + res.status);
        }

        return JSON.parse(texto);
    })
    .then(data => {
        if (data.mensaje === "Pago eliminado correctamente") {
            mostrarExitoPago(data.mensaje);
            cargarPagos();
        } else {
            mostrarFracasoPago(data.mensaje);
        }
    })
    .catch(error => {
        console.error("Error al eliminar:", error);
        mostrarFracasoPago("Error al eliminar pago.");
    });
}

function condicionesPago() {
    let idInscripcion = $("#idInscripcion").val().trim();
    let monto = $("#monto").val().trim();
    let metodoPago = $("#metodoPago").val().trim();

    limpiarErroresPago();

    if (idInscripcion === "") {
        marcarErrorPago("#idInscripcion");
        mostrarFracasoPago("Debe ingresar la inscripción del pago");
        return false;
    }

    if (monto === "") {
        marcarErrorPago("#monto");
        mostrarFracasoPago("El monto no puede estar vacío");
        return false;
    }

    if (isNaN(monto) || parseFloat(monto) <= 0) {
        marcarErrorPago("#monto");
        mostrarFracasoPago("El monto debe ser mayor a cero");
        return false;
    }

    if (metodoPago === "") {
        marcarErrorPago("#metodoPago");
        mostrarFracasoPago("El método de pago no puede estar vacío");
        return false;
    }

    if (metodoPago.length > 50) {
        marcarErrorPago("#metodoPago");
        mostrarFracasoPago("El método de pago no puede tener más de 50 caracteres");
        return false;
    }

    return true;
}

function limpiarFormularioPago() {
    editandoPago = false;

    $("#idPago").val("");
    $("#idInscripcion").val("");
    $("#monto").val("");
    $("#fechaPago").val("");
    $("#metodoPago").val("");
    $("#estadoPago").val("true");

    $("#btnGuardarPago").html(`
        <i class="ti ti-device-floppy"></i>
        Guardar pago
    `);
}

function mostrarExitoPago(mensaje) {
    $("#alertaPago")
        .removeClass("alerta-error")
        .addClass("alerta-exito")
        .show();

    $("#mensajeAlertaPago").text(mensaje);
}

function mostrarFracasoPago(mensaje) {
    $("#alertaPago")
        .removeClass("alerta-exito")
        .addClass("alerta-error")
        .show();

    $("#mensajeAlertaPago").text(mensaje);
}

function ocultarMensajePago() {
    $("#alertaPago").hide();
    $("#mensajeAlertaPago").text("");
}

function marcarErrorPago(campo) {
    $(campo).closest(".input-ic").addClass("input-error");
}

function limpiarErroresPago() {
    $(".input-ic").removeClass("input-error");
}