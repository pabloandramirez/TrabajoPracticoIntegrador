package interfaces;

import dominio.Vehiculo;
import exceptions.ServicioLavadoException;

public interface ServicioLavado {

    public void lavadoVehiculo(Vehiculo vehiculo) throws ServicioLavadoException, InterruptedException;
}
