package enums;

public enum TipoMotocicleta {
    DEPORTIVA("Deportiva"),
    CRUCERO("Crucero"),
    NAKED("Naked"),
    SCOOTER("Scooter"),
    TODOTERRENO("Todo Terreno");

    private final String descripcion;

    public String getDescripcion() {
        return descripcion;
    }

    TipoMotocicleta(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDetalle() {
        switch (this) {
            case DEPORTIVA:
                return "dominio.Motocicleta diseñada para altas velocidades y rendimiento en carretera.";
            case CRUCERO:
                return "dominio.Motocicleta cómoda para viajes largos, con una posición de conducción relajada.";
            case NAKED:
                return "dominio.Motocicleta sin carenado, con un diseño minimalista y versátil.";
            case SCOOTER:
                return "dominio.Motocicleta ligera y fácil de manejar, ideal para desplazamientos urbanos.";
            case TODOTERRENO:
                return "dominio.Motocicleta diseñada para manejarse en diversos tipos de terreno, " +
                        "tanto en carretera como fuera de ella.";
            default:
                return "Tipo de motocicleta desconocido.";
        }
    }
}
