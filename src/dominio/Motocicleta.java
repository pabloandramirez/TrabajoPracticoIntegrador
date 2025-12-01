package dominio;

import enums.TipoMotocicleta;

import java.io.Serial;
import java.io.Serializable;

public class Motocicleta extends Vehiculo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private TipoMotocicleta tipoMotocicleta;

    public TipoMotocicleta getTipoMotocicleta() {
        return tipoMotocicleta;
    }

    public void setTipoMotocicleta(TipoMotocicleta tipoMotocicleta) {
        this.tipoMotocicleta = tipoMotocicleta;
    }

    public Motocicleta() {
    }

    public Motocicleta(String marca, String modelo, int anio, boolean nuevo,
                       String color, TipoMotocicleta tipoMotocicleta) {
        super(marca, modelo, anio, nuevo, color);
        this.tipoMotocicleta = tipoMotocicleta;
    }

    @Override
    public String toString() {
        return "Motocicleta{" +
                super.toString() +
                ", tipo de motocicleta = " + tipoMotocicleta.getDescripcion() +
                '}';
    }
}
