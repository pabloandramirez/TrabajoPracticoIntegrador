package interfaces;

import dominio.Vehiculo;
import exceptions.ServicioLavadoException;
import exceptions.ServicioTecnicoException;

public interface ServicioTaller {

    public void servicioTecnico(Vehiculo vehiculo) throws ServicioTecnicoException, ServicioLavadoException, InterruptedException;

}
