package enums;

public enum TipoAutomovil {
    SEDAN("Sedan"),
    SUV("Suv"),
    CONVERTIBLE("Convertible"),
    COUPE("Coupe"),
    WAGON("Wagon");

    private final String descripcion;

    public String getDescripcion() {
        return descripcion;
    }

    TipoAutomovil(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDetalle() {
        switch (this) {
            case SEDAN:
                return "Automóvil de cuatro puertas con maletero separado.";
            case SUV:
                return "Vehículo utilitario deportivo, ideal para terrenos difíciles.";
            case CONVERTIBLE:
                return "Automóvil con techo retráctil.";
            case COUPE:
                return "Automóvil de dos puertas con estilo deportivo.";
            case WAGON:
                return "Automóvil con espacio adicional de carga en la parte trasera.";
            default:
                return "Tipo de automóvil desconocido.";
        }
    }

}
