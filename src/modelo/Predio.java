package modelo;

/**
 * Representa un predio del archivo catastral.
 */
public class Predio {

    private final String npn;
    private final String municipio;
    private final String direccion;
    private final String ficha;

    public Predio(String npn, String municipio, String direccion, String ficha) {
        this.npn = npn;
        this.municipio = municipio;
        this.direccion = direccion;
        this.ficha = ficha;
    }

    public String getNpn() {
        return npn;
    }

    public String getMunicipio() {
        return municipio;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getFicha() {
        return ficha;
    }

    /** Devuelve el valor del predio para la columna indicada. */
    public String getValor(Columna columna) {
        return columna.valorDe(this);
    }
}
