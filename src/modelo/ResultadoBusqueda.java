package modelo;

/**
 * Resultado de una busqueda completa (ordenar + buscar): las filas que
 * coinciden y el tiempo total que tomo todo el proceso.
 */
public class ResultadoBusqueda {

    private final BusquedaBinaria.Rango rango;
    private final long nanosegundos;

    public ResultadoBusqueda(BusquedaBinaria.Rango rango, long nanosegundos) {
        this.rango = rango;
        this.nanosegundos = nanosegundos;
    }

    public BusquedaBinaria.Rango getRango() {
        return rango;
    }

    public long getNanosegundos() {
        return nanosegundos;
    }

    /** Tiempo con el formato HH:mm:ss.SSS */
    public String getTiempoFormateado() {
        long milisegundos = nanosegundos / 1_000_000;
        long horas = milisegundos / 3_600_000;
        long minutos = (milisegundos / 60_000) % 60;
        long segundos = (milisegundos / 1000) % 60;
        long milis = milisegundos % 1000;
        return String.format("%02d:%02d:%02d.%03d", horas, minutos, segundos, milis);
    }
}
