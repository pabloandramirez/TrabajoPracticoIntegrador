package dominio;

import enums.TipoAutomovil;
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

    @Override
    public String toCSV() {
        return "id: " + super.getId() + ", marca: " + super.getMarca() + ", modelo: " + super.getModelo() + ", año: " +
                super.getAnio() + ", nuevo: " + super.isNuevo() + ", mantenimiento preventivo: " +
                super.isMantenimientoPreventivo() + ", color: " + super.getColor() + ", tipo de camioneta: " +
                tipoCamioneta.getDescripcion();
    }


    public Camioneta(int id, String marca, String modelo, int anio, boolean nuevo, boolean mantenimientoPreventivo,
                     String color, TipoCamioneta tipoCamioneta) {
        super(id, marca, modelo, anio, nuevo, mantenimientoPreventivo, color);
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
