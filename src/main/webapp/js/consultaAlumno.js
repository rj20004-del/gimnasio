/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */
$(document).ready(function() {
    cargarTablaConsulta();
});

function cargarTablaConsulta() {
    $.ajax({
        url: window.APP_CONTEXT + "/ConsultaAlumnoServlet",
        type: "GET",
        dataType: "json",
        success: function(data) {
            if (data.length === 0) {
                $("#tablaConsultaContainer").html('<div class="alert alert-info text-center m-3">No hay alumnos registrados en el sistema.</div>');
                $("#infoRegistros").text("Mostrando 0 de 0 alumnos");
                return;
            }

            // Construcción del HTML con el diseño de cabecera oscura y bordes definidos
            let html = `
                <table class="table table-bordered table-striped align-middle m-0">
                    <thead class="table-dark">
                        <tr>
                            <th scope="col" style="width: 5%; text-align: center;">#</th>
                            <th scope="col">Nombre Completo</th>
                            <th scope="col">Contacto / Teléfono</th>
                            <th scope="col">Correo Electrónico</th>
                            <th scope="col">Rol del Sistema</th>
                            <th scope="col" style="text-align: center;">Membresías Activas</th>
                            <th scope="col" style="text-align: center;">Estado</th>
                        </tr>
                    </thead>
                    <tbody>
            `;

            $.each(data, function(index, alumno) {
                let badgeEstado = alumno.estado 
                    ? '<span class="badge bg-success">Activo</span>' 
                    : '<span class="badge bg-danger">Inactivo</span>';
                    
                let badgeInscripciones = alumno.inscripcionesActivas > 0
                    ? `<span class="badge bg-primary rounded-pill">${alumno.inscripcionesActivas} Plan(es)</span>`
                    : '<span class="badge bg-secondary rounded-pill">Ninguno</span>';

                html += `
                    <tr>
                        <td style="text-align: center; font-weight: 600;">${alumno.id}</td>
                        <td>${alumno.nombre} ${alumno.apellido}</td>
                        <td>${alumno.telefono ? alumno.telefono : '<span class="text-muted">No asignado</span>'}</td>
                        <td><i class="ti ti-mail text-muted me-1"></i>${alumno.correo}</td>
                        <td style="text-transform: capitalize;"><i class="ti ti-shield text-muted me-1"></i>${alumno.rol}</td>
                        <td style="text-align: center;">${badgeInscripciones}</td>
                        <td style="text-align: center;">${badgeEstado}</td>
                    </tr>
                `;
            });

            html += `
                    </tbody>
                </table>
            `;

            $("#tablaConsultaContainer").html(html);
            $("#infoRegistros").text(`Mostrando 1-${data.length} de ${data.length} alumnos registrados`);
        },
        error: function(xhr, status, error) {
            console.error("Error al recuperar el catálogo:", error);
            $("#tablaConsultaContainer").html('<div class="alert alert-danger text-center m-3">Error crítico al conectar con el servidor de datos.</div>');
            $("#infoRegistros").text("Error en la carga.");
        }
    });
}

