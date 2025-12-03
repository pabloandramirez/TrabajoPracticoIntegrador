package dominio;

import enums.TipoAutomovil;
import enums.TipoCamioneta;
import enums.TipoMotocicleta;

public abstract class Vehiculo {
    private int id;
    private String marca;
    private String modelo;
    private Integer anio;
    private boolean nuevo;
    private boolean mantenimientoPreventivo;//atributo tenido en cuenta solo para vehiculos usados (nuevo=false)
    private String color;

    public int getId() {
        return id;
    }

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

    public Vehiculo(int id, String marca, String modelo, int anio, boolean nuevo, boolean mantenimientoPreventivo, String color) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.nuevo = nuevo;
        this.mantenimientoPreventivo = mantenimientoPreventivo;
        this.color = color;
    }
    public abstract String toCSV();

    public static Vehiculo fromCSV(String linea) {
        String[] partes = linea.split(", ");

        // Determinar el tipo basándose en la cantidad de campos o un identificador
        if (partes[7].split(": ")[0].equals("tipo de motocicleta")) {
            return crearMoto(linea);
        } else if (partes[7].split(": ")[0].equals("tipo de automovil")) {
            return crearAutomovil(linea);
        } else {
            return crearCamioneta(linea);
        }
    }

    private static Automovil crearAutomovil(String linea) {
        String[] partes = linea.split(", ");
        int id = Integer.parseInt(partes[0].split(": ")[1]);
        String marca = partes[1].split(": ")[1];
        String modelo = partes[2].split(": ")[1];
        int anio = Integer.parseInt(partes[3].split(": ")[1]);
        boolean nuevo = Boolean.parseBoolean(partes[4].split(": ")[1]);
        boolean mantenimientoPreventivo = Boolean.parseBoolean(partes[5].split(": ")[1]);
        String color = partes[6].split(": ")[1];
        TipoAutomovil tipoAutomovil = TipoAutomovil.valueOf(partes[7].split(": ")[1].toUpperCase());

        return new Automovil(id, marca, modelo, anio, nuevo, mantenimientoPreventivo, color, tipoAutomovil);
    }

    private static Motocicleta crearMoto(String linea) {
        String[] partes = linea.split(", ");
        int id = Integer.parseInt(partes[0].split(": ")[1]);
        String marca = partes[1].split(": ")[1];
        String modelo = partes[2].split(": ")[1];
        int anio = Integer.parseInt(partes[3].split(": ")[1]);
        boolean nuevo = Boolean.parseBoolean(partes[4].split(": ")[1]);
        boolean mantenimientoPreventivo = Boolean.parseBoolean(partes[5].split(": ")[1]);
        String color = partes[6].split(": ")[1];
        TipoMotocicleta tipoMotocicleta= TipoMotocicleta.valueOf(partes[7].split(": ")[1].toUpperCase());

        return new Motocicleta(id, marca, modelo, anio, mantenimientoPreventivo, nuevo, color, tipoMotocicleta);
    }

    private static Camioneta crearCamioneta(String linea) {
        String[] partes = linea.split(", ");
        int id = Integer.parseInt(partes[0].split(": ")[1]);
        String marca = partes[1].split(": ")[1];
        String modelo = partes[2].split(": ")[1];
        int anio = Integer.parseInt(partes[3].split(": ")[1]);
        boolean nuevo = Boolean.parseBoolean(partes[4].split(": ")[1]);
        boolean mantenimientoPreventivo = Boolean.parseBoolean(partes[5].split(": ")[1]);
        String color = partes[6].split(": ")[1];
        TipoCamioneta tipoCamioneta= TipoCamioneta.valueOf(partes[7].split(": ")[1].toUpperCase());

        return new Camioneta(id, marca, modelo, anio, nuevo, mantenimientoPreventivo, color, tipoCamioneta);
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
