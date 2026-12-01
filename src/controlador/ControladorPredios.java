package controlador;

import java.io.IOException;
import java.nio.file.Path;
import modelo.BusquedaBinaria;
import modelo.CatalogoPredios;
import modelo.Columna;
import modelo.ResultadoBusqueda;
import vista.VentanaPrincipal;

/**
 * Controlador: conecta la vista con el modelo.
 */
public class ControladorPredios {

    private final CatalogoPredios modelo;
    private final VentanaPrincipal vista;

    public ControladorPredios(CatalogoPredios modelo, VentanaPrincipal vista) {
        this.modelo = modelo;
        this.vista = vista;
        this.vista.agregarEscuchaBuscar(e -> buscar());
    }

    public void iniciar(Path archivo) {
        try {
            modelo.cargar(archivo);
            vista.mostrarPredios(modelo.getPredios());
        } catch (IOException ex) {
            vista.mostrarError("No se pudo leer el archivo " + archivo + ":\n" + ex.getMessage());
        }
        vista.setVisible(true);
    }

    private void buscar() {
        String criterio = vista.getCriterio().trim();
        if (criterio.isEmpty()) {
            vista.mostrarMensaje("Escriba el valor (o el inicio del valor) que desea buscar.");
            return;
        }

        Columna columna = vista.getColumnaSeleccionada();
        ResultadoBusqueda resultado = modelo.buscar(columna, criterio);
        BusquedaBinaria.Rango rango = resultado.getRango();

        vista.mostrarTiempo(resultado.getTiempoFormateado());
        vista.mostrarResultado(modelo.getPredios(), rango.getInicio(), rango.getFin());
        vista.mostrarEstado(rango.cantidad() + " resultado(s) en " + columna
                + " para \"" + criterio + "\" - lista ordenada por " + columna);

        if (rango.estaVacio()) {
            vista.mostrarMensaje("No se encontraron predios cuyo " + columna
                    + " empiece por \"" + criterio + "\".");
        }
    }
}
