package enums;

public enum TipoCamioneta {
    PICKUP("Pickup"),
    CROSSOVER("Crossover"),
    VAN("Van"),
    MINIVAN("Minivan");

    private final String descripcion;

    public String getDescripcion() {
        return descripcion;
    }

    TipoCamioneta(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDetalle() {
        switch (this) {
            case PICKUP:
                return "dominio.Camioneta con cabina y área de carga abierta.";
            case CROSSOVER:
                return "dominio.Camioneta que combina características de SUV y automóvil.";
            case VAN:
                return "Vehículo grande diseñado para transportar carga o pasajeros.";
            case MINIVAN:
                return "Vehículo espacioso diseñado para transportar pasajeros.";
            default:
                return "Tipo de camioneta desconocido.";
        }
    }
}
