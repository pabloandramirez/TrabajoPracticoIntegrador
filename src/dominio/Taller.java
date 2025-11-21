package dominio;

import exceptions.ServicioLavadoException;
import exceptions.ServicioTecnicoException;
import interfaces.ServicioTaller;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

public class Taller implements ServicioTaller, Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private Lavadero lavadero = new Lavadero();

    public Taller() {
    }

    @Override
    public void servicioTecnico(Vehiculo vehiculo) throws ServicioTecnicoException {
        try {
            if(!vehiculo.isNuevo()){
                System.out.println("Se inicia el servicio técnico del vehículo "+ vehiculo.toString());
                Thread.sleep(2000);
                vehiculo.setMantenimientoPreventivo(true);
                System.out.println("Se realizó el servicio técnico, el vehiculo "+vehiculo.toString()+
                        " esta apto para la venta."+ " Fecha de mantenimiento: "+ LocalDate.now()+
                        ". Se lleva para lavado y detallado para la exhibición");
                lavadero.lavadoVehiculo(vehiculo);
            } else{
                System.out.println("Este vehículo es nuevo, no necesita de servicio técnico para la venta");
            }
        } catch (InterruptedException e) {
            throw new ServicioTecnicoException("Error en el servicio tecnico del vehículo "+ vehiculo.toString()
            +". Motivo: "+e.getMessage());
        } catch (ServicioLavadoException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}


