package vista;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import modelo.Columna;
import modelo.Predio;

/**
 * Modelo de la tabla: columna "#" (consecutivo) mas las 4 columnas del predio.
 */
public class PrediosTableModel extends AbstractTableModel {

    private static final String[] TITULOS = {
        "#", Columna.NPN.getTitulo(), Columna.MUNICIPIO.getTitulo(),
        Columna.DIRECCION.getTitulo(), Columna.FICHA.getTitulo()
    };

    private List<Predio> predios = new ArrayList<>();

    public void setPredios(List<Predio> predios) {
        this.predios = predios;
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return predios.size();
    }

    @Override
    public int getColumnCount() {
        return TITULOS.length;
    }

    @Override
    public String getColumnName(int columna) {
        return TITULOS[columna];
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Predio predio = predios.get(fila);
        switch (columna) {
            case 0: return fila + 1;
            case 1: return predio.getNpn();
            case 2: return predio.getMunicipio();
            case 3: return predio.getDireccion();
            case 4: return predio.getFicha();
            default: return "";
        }
    }
}
