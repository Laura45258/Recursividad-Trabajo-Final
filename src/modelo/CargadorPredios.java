package modelo;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Lee el archivo plano (CSV) y lo convierte en una lista de {@link Predio}.
 *
 * Formato: npn,municipio,direccion,ficha (con encabezado).
 * Algunas direcciones traen comas sin comillas, por eso el NPN y el municipio
 * se toman del inicio de la linea, la ficha del final y lo que queda en el
 * medio es la direccion.
 */
public class CargadorPredios {

    private static final int MINIMO_CAMPOS = 4;

    public List<Predio> cargar(Path archivo) throws IOException {
        List<Predio> predios = new ArrayList<>();
        try (BufferedReader lector = Files.newBufferedReader(archivo, StandardCharsets.UTF_8)) {
            lector.readLine(); // se omite el encabezado
            String linea;
            while ((linea = lector.readLine()) != null) {
                Predio predio = convertirLinea(linea);
                if (predio != null) {
                    predios.add(predio);
                }
            }
        }
        return predios;
    }

    private Predio convertirLinea(String linea) {
        if (linea.isBlank()) {
            return null;
        }
        String[] campos = linea.split(",", -1);
        if (campos.length < MINIMO_CAMPOS) {
            return null;
        }
        int ultimo = campos.length - 1;
        String npn = campos[0].trim();
        String municipio = campos[1].trim();
        String ficha = campos[ultimo].trim();
        String direccion = unir(campos, 2, ultimo - 1);
        return new Predio(npn, municipio, direccion, ficha);
    }

    private String unir(String[] campos, int desde, int hasta) {
        StringBuilder texto = new StringBuilder();
        for (int i = desde; i <= hasta; i++) {
            if (i > desde) {
                texto.append(',');
            }
            texto.append(campos[i]);
        }
        return texto.toString().trim();
    }
}
