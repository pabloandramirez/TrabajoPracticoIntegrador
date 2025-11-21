package dominio;

public abstract class Vehiculo {
    private String marca;
    private String modelo;
    private Integer anio;
    private boolean nuevo;
    private boolean mantenimientoPreventivo=false;//atributo tenido en cuenta solo para vehiculos usados (nuevo=false)
    private String color;

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public boolean isNuevo() {
        return nuevo;
    }

    public void setNuevo(boolean nuevo) {
        this.nuevo = nuevo;
    }

    public boolean isMantenimientoPreventivo() {
        return mantenimientoPreventivo;
    }

    public void setMantenimientoPreventivo(boolean mantenimientoPreventivo) {
        this.mantenimientoPreventivo = mantenimientoPreventivo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Vehiculo() {
    }

    public Vehiculo(String marca, String modelo, int anio, boolean nuevo, String color) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.nuevo = nuevo;
        this.color = color;
    }

    @Override
    public String toString() {
        return "marca=" + marca +
                ", modelo = " + modelo +
                ", año = " + anio +
                ", nuevo = " + nuevo +
                ", color = " + color;
    }
}
