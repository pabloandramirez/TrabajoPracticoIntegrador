package dominio;

import enums.TipoAutomovil;

import java.io.Serial;
import java.io.Serializable;

public class Automovil extends Vehiculo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private TipoAutomovil tipoAutomovil;

    public TipoAutomovil getTipoAutomovil() {
        return tipoAutomovil;
    }

    public void setTipoAutomovil(TipoAutomovil tipoAutomovil) {
        this.tipoAutomovil = tipoAutomovil;
    }

    public Automovil() {
    }

    public Automovil(String marca, String modelo, int anio, boolean nuevo,
                     String color, TipoAutomovil tipoAutomovil) {
        super(marca, modelo, anio, nuevo, color);
        this.tipoAutomovil = tipoAutomovil;
    }

    @Override
    public String toString() {
        return "Automovil{" +
                super.toString() +
                ", tipo de automovil = " + tipoAutomovil.getDescripcion() +
                '}';
    }
}
