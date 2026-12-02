document.addEventListener("DOMContentLoaded", function () {

    // 1. Confirmar antes de eliminar registros
    document.querySelectorAll("[data-confirm]").forEach(function (elemento) {
        elemento.addEventListener("submit", function (evento) {
            const mensaje = elemento.dataset.confirm ||
                "¿Estás seguro de que deseas eliminar este registro?";

            if (!confirm(mensaje)) {
                evento.preventDefault();
            }
        });
    });

    // 2. Validar formularios
    document.querySelectorAll("form[data-validate]").forEach(function (formulario) {
        formulario.addEventListener("submit", function (evento) {

            if (!formulario.checkValidity()) {
                evento.preventDefault();
                evento.stopPropagation();

                formulario.reportValidity();
            }
        });
    });

    // 3. Calcular subtotales y total de pedidos
    function calcularPedido() {
        let total = 0;

        document.querySelectorAll("[data-detalle-pedido]").forEach(function (fila) {
            const cantidad = parseFloat(
                fila.querySelector("[data-cantidad]")?.value
            ) || 0;

            const precio = parseFloat(
                fila.querySelector("[data-precio]")?.value
            ) || 0;

            const subtotal = cantidad * precio;

            const campoSubtotal = fila.querySelector("[data-subtotal]");

            if (campoSubtotal) {
                campoSubtotal.textContent = subtotal.toLocaleString(
                    "es-CO",
                    { minimumFractionDigits: 2, maximumFractionDigits: 2 }
                );
            }

            total += subtotal;
        });

        const totalPedido = document.querySelector("[data-total-pedido]");

        if (totalPedido) {
            totalPedido.textContent = total.toLocaleString(
                "es-CO",
                { minimumFractionDigits: 2, maximumFractionDigits: 2 }
            );
        }
    }

    document.querySelectorAll("[data-cantidad], [data-precio]").forEach(function (campo) {
        campo.addEventListener("input", calcularPedido);
    });

    calcularPedido();

    // 4. Filtro de búsqueda visual en tablas
    document.querySelectorAll("[data-live-search]").forEach(function (buscador) {
        buscador.addEventListener("input", function () {
            const texto = buscador.value.toLowerCase();
            const tabla = document.querySelector(buscador.dataset.liveSearch);

            if (!tabla) return;

            tabla.querySelectorAll("[data-search-row]").forEach(function (fila) {
                fila.hidden = !fila.textContent.toLowerCase().includes(texto);
            });
        });
    });

    // 5. Cerrar alertas automáticamente
    document.querySelectorAll(".alert[data-auto-close]").forEach(function (alerta) {
        setTimeout(function () {
            alerta.remove();
        }, 4000);
    });

});