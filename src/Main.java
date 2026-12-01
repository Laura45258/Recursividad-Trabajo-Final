import controlador.ControladorPredios;
import java.nio.file.Path;
import java.nio.file.Paths;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import modelo.CatalogoPredios;
import vista.VentanaPrincipal;

/**
 * Punto de entrada. Uso: java Main [ruta/al/predios.csv]
 * Si no se indica ruta se usa data/predios.csv
 */
public class Main {

    private static final String ARCHIVO_POR_DEFECTO = "data/predios.csv";

    public static void main(String[] args) {
        Path archivo = Paths.get(args.length > 0 ? args[0] : ARCHIVO_POR_DEFECTO);
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignorada) {
                // si falla se usa el aspecto por defecto
            }
            new ControladorPredios(new CatalogoPredios(), new VentanaPrincipal()).iniciar(archivo);
        });
    }
}
