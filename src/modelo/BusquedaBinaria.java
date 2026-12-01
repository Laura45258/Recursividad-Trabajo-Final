package modelo;

import java.util.List;

/**
 * Busqueda binaria recursiva sobre una lista de predios YA ORDENADA por la
 * columna indicada.
 *
 * Como el usuario puede escribir el criterio de forma parcial (prefijo), pueden
 * existir varias filas que cumplan. Por eso se hacen dos busquedas binarias:
 * una para hallar la primera coincidencia y otra para hallar la ultima. Al
 * estar ordenada la lista, todas las coincidencias quedan contiguas.
 */
public class BusquedaBinaria {

    /** Rango de filas [inicio, fin] que cumplen el criterio. Vacio si inicio > fin. */
    public static class Rango {
        private final int inicio;
        private final int fin;

        public Rango(int inicio, int fin) {
            this.inicio = inicio;
            this.fin = fin;
        }

        public int getInicio() {
            return inicio;
        }

        public int getFin() {
            return fin;
        }

        public boolean estaVacio() {
            return inicio > fin;
        }

        public int cantidad() {
            return estaVacio() ? 0 : fin - inicio + 1;
        }
    }

    public Rango buscar(List<Predio> ordenada, Columna columna, String criterio) {
        String prefijo = criterio.trim();
        int primero = primeraCoincidencia(ordenada, columna, prefijo, 0, ordenada.size() - 1, -1);
        if (primero == -1) {
            return new Rango(0, -1);
        }
        int ultimo = ultimaCoincidencia(ordenada, columna, prefijo, primero, ordenada.size() - 1, primero);
        return new Rango(primero, ultimo);
    }

    private int primeraCoincidencia(List<Predio> lista, Columna columna, String prefijo,
                                    int inicio, int fin, int encontrado) {
        if (inicio > fin) {
            return encontrado;
        }
        int medio = inicio + (fin - inicio) / 2;
        int comparacion = compararConPrefijo(lista.get(medio).getValor(columna), prefijo);
        if (comparacion == 0) {
            // coincide: se guarda y se sigue buscando hacia la izquierda
            return primeraCoincidencia(lista, columna, prefijo, inicio, medio - 1, medio);
        }
        if (comparacion < 0) {
            return primeraCoincidencia(lista, columna, prefijo, medio + 1, fin, encontrado);
        }
        return primeraCoincidencia(lista, columna, prefijo, inicio, medio - 1, encontrado);
    }

    private int ultimaCoincidencia(List<Predio> lista, Columna columna, String prefijo,
                                   int inicio, int fin, int encontrado) {
        if (inicio > fin) {
            return encontrado;
        }
        int medio = inicio + (fin - inicio) / 2;
        int comparacion = compararConPrefijo(lista.get(medio).getValor(columna), prefijo);
        if (comparacion == 0) {
            // coincide: se guarda y se sigue buscando hacia la derecha
            return ultimaCoincidencia(lista, columna, prefijo, medio + 1, fin, medio);
        }
        if (comparacion < 0) {
            return ultimaCoincidencia(lista, columna, prefijo, medio + 1, fin, encontrado);
        }
        return ultimaCoincidencia(lista, columna, prefijo, inicio, medio - 1, encontrado);
    }

    /**
     * Compara solo los primeros caracteres del valor contra el prefijo.
     * 0 = el valor empieza por el prefijo, &lt;0 = va antes, &gt;0 = va despues.
     */
    private int compararConPrefijo(String valor, String prefijo) {
        int largo = Math.min(valor.length(), prefijo.length());
        int comparacion = valor.substring(0, largo).compareToIgnoreCase(prefijo.substring(0, largo));
        if (comparacion != 0) {
            return comparacion;
        }
        // si el valor es mas corto que el prefijo, va antes
        return valor.length() < prefijo.length() ? -1 : 0;
    }
}
