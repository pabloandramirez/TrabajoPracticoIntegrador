package dominio;

import exceptions.ServicioLavadoException;
import exceptions.ServicioTecnicoException;
import interfaces.ServicioLavado;

import java.io.Serial;
import java.io.Serializable;

public class Lavadero implements Serializable, ServicioLavado {
    @Serial
    private static final long serialVersionUID = 1L;

    public Lavadero() {
    }

    @Override
    public void lavadoVehiculo(Vehiculo vehiculo) throws ServicioLavadoException {
        try {
            System.out.println("Se inicia el proceso de lavado y encerado del vehículo "+
                    vehiculo.toString());
            Thread.sleep(2000);
            System.out.println("Se realiza lavado, encerado y el vehículo "+
                    vehiculo.toString()+" está listo para exposición");
        }  catch (InterruptedException e) {
            throw new ServicioLavadoException("Error en el servicio de lavado del vehículo "+ vehiculo.toString()
                    +". Motivo: "+e.getMessage());
        }
    }
}
