package modelo;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Fachada del modelo: guarda la lista de predios y ofrece la operacion de
 * buscar (que primero ordena por la columna elegida y luego busca).
 */
public class CatalogoPredios {

    private final CargadorPredios cargador = new CargadorPredios();
    private final Quicksort ordenador = new Quicksort();
    private final BusquedaBinaria buscador = new BusquedaBinaria();

    private List<Predio> predios = new ArrayList<>();

    public void cargar(Path archivo) throws IOException {
        predios = cargador.cargar(archivo);
    }

    public List<Predio> getPredios() {
        return Collections.unmodifiableList(predios);
    }

    public int cantidad() {
        return predios.size();
    }

    /**
     * 1) Ordena la lista por la columna con Quicksort.
     * 2) Busca con busqueda binaria todas las filas que empiezan por el criterio.
     * Se mide el tiempo de los dos pasos juntos.
     */
    public ResultadoBusqueda buscar(Columna columna, String criterio) {
        long inicio = System.nanoTime();

        ordenador.ordenar(predios, columna.comparador());
        BusquedaBinaria.Rango rango = buscador.buscar(predios, columna, criterio);

        long duracion = System.nanoTime() - inicio;
        return new ResultadoBusqueda(rango, duracion);
    }
}
