
package com.example.conversor.view;

import com.example.conversor.model.RegistroConversion;
import com.example.conversor.model.UnidadTemperatura;
import com.example.conversor.service.ConversorService;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import java.util.ArrayList;
import java.util.Map;

@Route("")
@PageTitle("Conversor de Temperatura")
public class ConversorView extends VerticalLayout {

    private final ConversorService conversorService;

    private final NumberField campoValor = new NumberField("Temperatura");

    private final ComboBox<UnidadTemperatura> unidadOrigen =
            new ComboBox<>("Unidad de origen");

    private final ComboBox<UnidadTemperatura> unidadDestino =
            new ComboBox<>("Unidad de destino");

    private final Span resultado = new Span("Aquí aparecerá el resultado");

    private final Grid<Map.Entry<UnidadTemperatura, Double>>
            tablaEquivalencias = new Grid<>();

    private final Grid<RegistroConversion> tablaHistorial =
            new Grid<>(RegistroConversion.class, false);

    public ConversorView(ConversorService conversorService) {

        this.conversorService = conversorService;

        configurarPagina();
        configurarCampos();
        configurarTablas();

        add(
                crearEncabezado(),
                crearPanelConversion(),
                crearPanelEquivalencias(),
                crearPanelHistorial()
        );

        actualizarHistorial();
    }

    private void configurarPagina() {

        setSizeFull();
        setMaxWidth("1100px");
        getStyle().set("margin", "0 auto");
        getStyle().set("padding", "30px");
        getStyle().set("background", "#f5f3fa");

        setAlignItems(Alignment.STRETCH);
        setSpacing(true);
    }

    private VerticalLayout crearEncabezado() {

        H1 titulo = new H1("Conversor de Temperatura");
        titulo.getStyle()
                .set("color", "#54258a")
                .set("margin-bottom", "0");

        Paragraph descripcion = new Paragraph(
                "Convierte temperaturas entre Celsius, Fahrenheit, "
                + "Kelvin, Rankine y Réaumur."
        );

        descripcion.getStyle().set("color", "#666666");

        VerticalLayout encabezado = new VerticalLayout(
                titulo, descripcion
        );

        encabezado.setPadding(false);
        encabezado.setSpacing(false);

        return encabezado;
    }

    private void configurarCampos() {

        campoValor.setWidthFull();
        campoValor.setStep(0.1);
        campoValor.setClearButtonVisible(true);

        unidadOrigen.setWidthFull();
        unidadDestino.setWidthFull();

        unidadOrigen.setItems(conversorService.getUnidades());
        unidadDestino.setItems(conversorService.getUnidades());

        unidadOrigen.setItemLabelGenerator(
                UnidadTemperatura::getDescripcion
        );

        unidadDestino.setItemLabelGenerator(
                UnidadTemperatura::getDescripcion
        );

        if (!conversorService.getUnidades().isEmpty()) {
            unidadOrigen.setValue(
                    conversorService.getUnidades().get(0)
            );

            if (conversorService.getUnidades().size() > 1) {
                unidadDestino.setValue(
                        conversorService.getUnidades().get(1)
                );
            }
        }
    }

    private VerticalLayout crearPanelConversion() {

        H2 subtitulo = new H2("Realizar conversión");

        Button botonIntercambiar = new Button(
                "⇄ Intercambiar",
                event -> intercambiarUnidades()
        );

        Button botonConvertir = new Button(
                "Convertir",
                event -> convertirTemperatura()
        );

        botonConvertir.getStyle()
                .set("background", "#54258a")
                .set("color", "white")
                .set("font-weight", "bold");

        botonIntercambiar.getStyle()
                .set("background", "#e9ddf5")
                .set("color", "#54258a");

        HorizontalLayout campos = new HorizontalLayout(
                unidadOrigen,
                botonIntercambiar,
                unidadDestino
        );

        campos.setWidthFull();
        campos.setAlignItems(Alignment.END);
        campos.setFlexGrow(1, unidadOrigen);
        campos.setFlexGrow(1, unidadDestino);

        resultado.getStyle()
                .set("display", "block")
                .set("background", "#f0e8fa")
                .set("color", "#54258a")
                .set("font-size", "22px")
                .set("font-weight", "bold")
                .set("padding", "20px")
                .set("border-radius", "10px");

        VerticalLayout panel = new VerticalLayout(
                subtitulo,
                campoValor,
                campos,
                botonConvertir,
                resultado
        );

        configurarPanel(panel);

        return panel;
    }

    private VerticalLayout crearPanelEquivalencias() {

        H2 titulo = new H2("Tabla de equivalencias");

        Paragraph descripcion = new Paragraph(
                "Consulta el valor equivalente en las cinco unidades."
        );

        tablaEquivalencias.addColumn(
                entrada -> entrada.getKey().getNombre()
        ).setHeader("Unidad");

        tablaEquivalencias.addColumn(
                entrada -> entrada.getKey().getSimbolo()
        ).setHeader("Símbolo");

        tablaEquivalencias.addColumn(
                entrada -> String.format(
                        "%.4f", entrada.getValue()
                )
        ).setHeader("Valor convertido");

        tablaEquivalencias.setWidthFull();

        VerticalLayout panel = new VerticalLayout(
                titulo,
                descripcion,
                tablaEquivalencias
        );

        configurarPanel(panel);

        return panel;
    }

    private VerticalLayout crearPanelHistorial() {

        H2 titulo = new H2("Historial de conversiones");

        tablaHistorial.addColumn(
                registro -> registro.getFechaHoraFormateada()
        ).setHeader("Fecha y hora");

        tablaHistorial.addColumn(
                registro -> String.format(
                        "%.2f", registro.getValorOriginal()
                )
        ).setHeader("Valor original");

        tablaHistorial.addColumn(
                registro -> registro.getUnidadOrigen().getSimbolo()
        ).setHeader("Origen");

        tablaHistorial.addColumn(
                registro -> String.format(
                        "%.2f", registro.getValorConvertido()
                )
        ).setHeader("Resultado");

        tablaHistorial.addColumn(
                registro -> registro.getUnidadDestino().getSimbolo()
        ).setHeader("Destino");

        tablaHistorial.setWidthFull();
        tablaHistorial.setHeight("280px");

        Button botonLimpiar = new Button(
                "Limpiar historial",
                event -> limpiarHistorial()
        );

        botonLimpiar.getStyle()
                .set("background", "#b52c45")
                .set("color", "white");

        VerticalLayout panel = new VerticalLayout(
                titulo,
                tablaHistorial,
                botonLimpiar
        );

        configurarPanel(panel);

        return panel;
    }

    private void configurarTablas() {
        tablaHistorial.setAllRowsVisible(false);
        tablaEquivalencias.setAllRowsVisible(true);
    }

    private void configurarPanel(VerticalLayout panel) {

        panel.setWidthFull();
        panel.setPadding(true);
        panel.setSpacing(true);

        panel.getStyle()
                .set("background", "white")
                .set("border-radius", "12px")
                .set("padding", "24px")
                .set("box-shadow", "0 2px 10px rgba(0,0,0,0.06)");
    }

    private void convertirTemperatura() {

        Double valor = campoValor.getValue();

        UnidadTemperatura origen = unidadOrigen.getValue();
        UnidadTemperatura destino = unidadDestino.getValue();

        if (valor == null) {
            mostrarError("Debes ingresar una temperatura.");
            return;
        }

        try {

            RegistroConversion registro =
                    conversorService.convertir(
                            valor,
                            origen,
                            destino
                    );

            resultado.setText(
                    String.format(
                            "%.2f %s = %.2f %s",
                            registro.getValorOriginal(),
                            registro.getUnidadOrigen().getSimbolo(),
                            registro.getValorConvertido(),
                            registro.getUnidadDestino().getSimbolo()
                    )
            );

            Map<UnidadTemperatura, Double> equivalencias =
                    conversorService.convertirATodas(valor, origen);

            tablaEquivalencias.setItems(
                    new ArrayList<>(equivalencias.entrySet())
            );

            actualizarHistorial();

            Notification.show(
                    "Conversión realizada correctamente.",
                    2500,
                    Notification.Position.TOP_END
            ).addThemeVariants(
                    NotificationVariant.LUMO_SUCCESS
            );

        } catch (IllegalArgumentException e) {

            mostrarError(e.getMessage());

        } catch (Exception e) {

            mostrarError("Ocurrió un error al realizar la conversión.");
        }
    }

    private void intercambiarUnidades() {

        UnidadTemperatura origen = unidadOrigen.getValue();
        UnidadTemperatura destino = unidadDestino.getValue();

        unidadOrigen.setValue(destino);
        unidadDestino.setValue(origen);
    }

    private void actualizarHistorial() {

        tablaHistorial.setItems(
                new ArrayList<>(conversorService.getHistorial())
        );
    }

    private void limpiarHistorial() {

        conversorService.limpiarHistorial();

        actualizarHistorial();

        Notification.show(
                "El historial se ha limpiado correctamente.",
                2500,
                Notification.Position.TOP_END
        );
    }

    private void mostrarError(String mensaje) {

        Notification.show(
                mensaje,
                3500,
                Notification.Position.TOP_END
        ).addThemeVariants(
                NotificationVariant.LUMO_ERROR
        );
    }
}
