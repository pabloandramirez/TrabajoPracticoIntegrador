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

    @Override
    public String toCSV()  {
        return "id: " + super.getId() + ", marca: " + super.getMarca() + ", modelo: " + super.getModelo() + ", año: " +
                super.getAnio() + ", nuevo: " + super.isNuevo() + ", mantenimiento preventivo: " +
                super.isMantenimientoPreventivo() + ", color: " + super.getColor() + ", tipo de automovil: " +
                tipoAutomovil.getDescripcion();
    }

    public Automovil(int id, String marca, String modelo, int anio, boolean nuevo, boolean mantenimientoPreventivo,
                     String color, TipoAutomovil tipoAutomovil) {
        super(id, marca, modelo, anio, nuevo, mantenimientoPreventivo, color);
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
