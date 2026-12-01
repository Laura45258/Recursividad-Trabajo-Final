package modelo;

import java.util.Comparator;
import java.util.List;

/**
 * Ordenamiento rapido (Quicksort) recursivo.
 *
 * Como el archivo tiene muchisimos valores repetidos (por ejemplo solo hay 5
 * municipios en 50 mil filas), se usa particion en tres partes
 * (menores / iguales / mayores) con pivote de "mediana de tres". Asi se evita
 * el peor caso O(n^2) y la recursion no se vuelve demasiado profunda.
 */
public class Quicksort {

    public <T> void ordenar(List<T> lista, Comparator<T> comparador) {
        ordenar(lista, comparador, 0, lista.size() - 1);
    }

    private <T> void ordenar(List<T> lista, Comparator<T> comparador, int inicio, int fin) {
        if (inicio >= fin) { // caso base: 0 o 1 elementos
            return;
        }
        T pivote = medianaDeTres(lista, comparador, inicio, fin);

        int menor = inicio;   // [inicio, menor)  son menores al pivote
        int actual = inicio;  // [menor, actual)  son iguales al pivote
        int mayor = fin;      // (mayor, fin]     son mayores al pivote

        while (actual <= mayor) {
            int comparacion = comparador.compare(lista.get(actual), pivote);
            if (comparacion < 0) {
                intercambiar(lista, menor++, actual++);
            } else if (comparacion > 0) {
                intercambiar(lista, actual, mayor--);
            } else {
                actual++;
            }
        }

        // Llamadas recursivas sobre las zonas menores y mayores
        ordenar(lista, comparador, inicio, menor - 1);
        ordenar(lista, comparador, mayor + 1, fin);
    }

    private <T> T medianaDeTres(List<T> lista, Comparator<T> comparador, int inicio, int fin) {
        T a = lista.get(inicio);
        T b = lista.get(inicio + (fin - inicio) / 2);
        T c = lista.get(fin);
        if (comparador.compare(a, b) < 0) {
            if (comparador.compare(b, c) < 0) return b;
            return comparador.compare(a, c) < 0 ? c : a;
        }
        if (comparador.compare(a, c) < 0) return a;
        return comparador.compare(b, c) < 0 ? c : b;
    }

    private <T> void intercambiar(List<T> lista, int i, int j) {
        T temporal = lista.get(i);
        lista.set(i, lista.get(j));
        lista.set(j, temporal);
    }
}
