package dominio;

import enums.TipoCamioneta;

import java.io.Serial;
import java.io.Serializable;

public class Camioneta extends Vehiculo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private TipoCamioneta tipoCamioneta;

    public TipoCamioneta getTipoCamioneta() {
        return tipoCamioneta;
    }

    public void setTipoCamioneta(TipoCamioneta tipoCamioneta) {
        this.tipoCamioneta = tipoCamioneta;
    }

    public Camioneta() {
    }

    public Camioneta(String marca, String modelo, int anio, boolean nuevo,
                     String color, TipoCamioneta tipoCamioneta) {
        super(marca, modelo, anio, nuevo, color);
        this.tipoCamioneta = tipoCamioneta;
    }

    @Override
    public String toString() {
        return "Camioneta{" +
                super.toString() +
                ", tipo de camioneta = " + tipoCamioneta.getDescripcion() +
                '}';
    }
}
