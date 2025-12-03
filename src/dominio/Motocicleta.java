package dominio;

import enums.TipoCamioneta;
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

    @Override
    public String toCSV() {
        return "id: " + super.getId() + ", marca: " + super.getMarca() + ", modelo: " + super.getModelo() + ", año: " +
                super.getAnio() + ", nuevo: " + super.isNuevo() +  ", mantenimiento preventivo: " +
                super.isMantenimientoPreventivo() + ", color: " + super.getColor() + ", tipo de motocicleta: " +
                tipoMotocicleta.getDescripcion();
    }

    public Motocicleta(int id, String marca, String modelo, int anio, boolean nuevo, boolean mantenimientoPreventivo,
                       String color, TipoMotocicleta tipoMotocicleta) {
        super(id, marca, modelo, anio, nuevo, mantenimientoPreventivo, color);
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
