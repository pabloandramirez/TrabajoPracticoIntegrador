package interfaces;

import dominio.Vehiculo;
import exceptions.ServicioLavadoException;
import exceptions.ServicioTecnicoException;

public interface ServicioLavado {

    public void lavadoVehiculo(Vehiculo vehiculo) throws ServicioLavadoException, InterruptedException;
}
