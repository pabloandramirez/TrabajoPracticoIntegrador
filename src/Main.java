import dao.VehiculoPersistencia;
import dominio.*;
import enums.TipoAutomovil;
import enums.TipoCamioneta;
import enums.TipoMotocicleta;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;

public class Main {
    static Scanner entrada = new Scanner(System.in);
    static Taller taller = new Taller();
    public static VehiculoPersistencia vehiculoPersistencia = new VehiculoPersistencia();
    public static void main(String[] args) throws InterruptedException {
        String opcion;
        System.out.println("Sistema de registro, servicios de Taller y Lavado de vehículos");
        do {
            System.out.println("--------Ingrese un número para la operación que quiere realizar--------");
            System.out.println("1 -> Registrar un vehículo");
            System.out.println("2 -> Realizar servicio técnico y lavado de los vehículos usados, para exposicion");
            System.out.println("3 -> Mostrar todos los vehiculos registrados");
            System.out.println("4 -> Modificar un vehículo");
            System.out.println("5 -> Eliminar un vehículo");
            System.out.println("6 -> Salir");
            opcion = entrada.nextLine();

            switch (opcion.trim()) {
                case "1":
                    System.out.println("Ha seleccionado registrar un vehículo");
                    registrarVehiculo();
                    break;
                case "2":
                    System.out.println("Ha seleccionado realizar servicio técnico a un vehículo");
                    realizarServicioTecnico();
                    break;
                case "3":
                    System.out.println("Ha seleccionado mostrar todos los vehiculos registrados");
                    mostrarVehiculos();
                    break;
                case "4":
                    System.out.println("Ha seleccionado modificar un vehículo");
                    modificarVehiculo();
                    break;
                case "5":
                    System.out.println("Ha seleccionado eliminar un vehículo");
                    eliminarVehiculo();
                    break;
                case "6":
                    System.out.println("Saliendo del sistema...");
                    Thread.sleep(4000);
                    System.out.println("\n");
                    break;
                default:
                    System.out.println("Opción no válida. Por favor, intente de nuevo.");
            }
        } while (!opcion.equals("6"));
        entrada.close();
        System.out.println("Ha salido del sistema. ¡Hasta luego!");
    }

    private static void eliminarVehiculo() {
        System.out.println("Ingrese el ID del vehículo que desea eliminar:");
        int id = ingresoEntero();
        try {
            vehiculoPersistencia.eliminar(id);
        } catch (IOException e) {
            System.err.println("Error al eliminar el vehículo: " + e.getMessage());
        }
    }

    private static void mostrarVehiculos() {
        try {
            List<Vehiculo> vehiculos = vehiculoPersistencia.leerTodos();
            if (vehiculos.isEmpty()) {
                System.out.println("No hay vehículos registrados.");
            } else {
                System.out.println("Vehículos registrados:");
                for (Vehiculo v : vehiculos) {
                    System.out.println(v.toCSV());
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer los vehículos: " + e.getMessage());
        }
    }

    private static void modificarVehiculo() {
        System.out.println("Ingrese el ID del vehículo que desea modificar:");
        int id = ingresoEntero();
        try {
            Vehiculo vehiculoExistente = vehiculoPersistencia.buscarPorId(id);
            if (vehiculoExistente == null) {
                System.out.println("No se encontró un vehículo con el ID proporcionado.");
                return;
            }
            System.out.println("Vehículo encontrado: " + vehiculoExistente.toCSV());
            System.out.println("Ingrese los nuevos datos del vehículo:");

            System.out.println("Ingrese la marca del vehículo:");
            String marca = entrada.nextLine();
            System.out.println("Ingrese el modelo del vehículo:");
            String modelo = entrada.nextLine();
            System.out.println("Ingrese el año del vehículo:");
            int anio = ingresoEntero();
            boolean nuevo = false;
            if (anio >= LocalDateTime.now().getYear()-1){
                System.out.println("Es un vehiculo nuevo? Ingrese Si o No");
                nuevo = ingresoBooleanos();
            }
            System.out.println("Ingrese el color del vehículo:");
            String color = entrada.nextLine();

            // Actualizar los datos del vehículo existente
            vehiculoExistente.setMarca(marca);
            vehiculoExistente.setModelo(modelo);
            vehiculoExistente.setAnio(anio);
            vehiculoExistente.setNuevo(nuevo);
            vehiculoExistente.setColor(color);

            boolean modificado = vehiculoPersistencia.modificar(vehiculoExistente);
            if (modificado) {
                System.out.println("Vehículo modificado correctamente.");
            } else {
                System.out.println("No se pudo modificar el vehículo.");
            }
        } catch (IOException e) {
            System.err.println("Error al modificar el vehículo: " + e.getMessage());
        }
    }

    private static void realizarServicioTecnico() {
        System.out.println("Iniciando el servicio técnico y lavado de los vehículos usados para exposición...");
        Queue<Vehiculo> colaVehiculosUsados = null;
        try {
            colaVehiculosUsados = vehiculoPersistencia.cargarColaUsados();
            while (!colaVehiculosUsados.isEmpty()) {
                Vehiculo vehiculoActual = colaVehiculosUsados.poll();
                taller.servicioTecnico(vehiculoActual);
                vehiculoActual.setMantenimientoPreventivo(true);
                vehiculoPersistencia.modificar(vehiculoActual);
            }
            vehiculoPersistencia.eliminarColaUsados();
            System.out.println("Se han procesado todos los vehículos usados para exposición.");
        } catch (IOException e) {
            System.err.println("Error al leer la cola de vehículos usados: " + e.getMessage());
        } catch (exceptions.ServicioTecnicoException e) {
            System.err.println("Error durante el servicio técnico: " + e.getMessage());
        }
    }

    private static void registrarVehiculo() throws InterruptedException {
        String opcion;
        do {
            System.out.println("--------Ingrese un número para el tipo de vehiculo que quiere ingresar--------");
            System.out.println("1 -> Motovehiculo");
            System.out.println("2 -> Automovil");
            System.out.println("3 -> Camioneta");
            System.out.println("4 -> Volver al menu anterior");
            opcion = entrada.nextLine();
            String tipoVehiculo="";

            switch (opcion.trim()) {
                case "1":
                    System.out.println("Ha seleccionado registrar una motocicleta");
                    tipoVehiculo = "la motocicleta";
                    registrarVehiculoEspecifico(Integer.parseInt(opcion.trim()), tipoVehiculo);
                    break;
                case "2":
                    System.out.println("Ha seleccionado registrar un automovil");
                    tipoVehiculo = "el automovil";
                    registrarVehiculoEspecifico(Integer.parseInt(opcion.trim()), tipoVehiculo);
                    break;
                case "3":
                    System.out.println("Ha seleccionado registrar una camioneta");
                    tipoVehiculo = "la camioneta";
                    registrarVehiculoEspecifico(Integer.parseInt(opcion.trim()), tipoVehiculo);
                    break;
                case "4":
                    System.out.print("Volviendo al menu anterior...");
                    Thread.sleep(4000);
                    System.out.println("\n");
                    break;
                default:
                    System.out.println("Opción no válida. Por favor, intente de nuevo.");
                    break;
            }
        } while (!opcion.equals("4"));
    }

    private static void registrarVehiculoEspecifico(int opcion, String tipoVehiculo) throws InterruptedException {
        System.out.format("--------Ingrese los datos de %s a registrar--------", tipoVehiculo);
        System.out.println("\n");

        System.out.println("Ingrese la marca de "+tipoVehiculo);
        String marca = entrada.nextLine();
        System.out.println("Ingrese el modelo de "+tipoVehiculo);
        String modelo = entrada.nextLine();
        System.out.println("Ingrese el año");
        int anio= ingresoEntero();
        boolean nuevo = false;
        if (anio >= LocalDateTime.now().getYear()-1){
            System.out.println("Es un vehiculo nuevo? Ingrese Si o No");
            nuevo = ingresoBooleanos();
        }
        System.out.println("Ingrese el color del vehículo");
        String color = entrada.nextLine();
        System.out.println("Ingrese el tipo de "+tipoVehiculo+ " de la lista de opciones");
        Vehiculo nuevoVehiculoRegistrado = crearVehiculo(marca, modelo, anio, nuevo, color, opcion);
        System.out.println("Registrando el vehiculo...");
        try {
            if (!nuevoVehiculoRegistrado.isNuevo()) {
                vehiculoPersistencia.agregarColaUsados(nuevoVehiculoRegistrado);
            }
            vehiculoPersistencia.agregar(nuevoVehiculoRegistrado);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Thread.sleep(4000);
        System.out.println("Vehiculo: "+nuevoVehiculoRegistrado+", registrado con exito");
    }

    private static Vehiculo crearVehiculo(String marca, String modelo, int anio,
                                      boolean nuevo, String color, int opcion) {
        boolean valido = false;
        Vehiculo vehiculo = null;
        String opcionModelo = "";
        int indice = 0;
        try {
            indice = vehiculoPersistencia.generarNuevoId();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        boolean mantenimientoPreventivo = nuevo;
        switch (opcion){
            case 1:
                for (TipoMotocicleta tipoMoto: TipoMotocicleta.values()) {
                    System.out.println("-> "+tipoMoto.getDescripcion());
                }
                opcionModelo = entrada.nextLine();
                TipoMotocicleta tipoMotocicletaEnum = null;
                while(!valido){
                    try {
                        tipoMotocicletaEnum = TipoMotocicleta.valueOf(opcionModelo.trim().toUpperCase());
                        valido = true;
                    } catch (IllegalArgumentException e){
                        System.out.println("El modelo indicado no corresponde, ingrese nuevamente de los que figuran en" +
                                " la lista");
                        for (TipoMotocicleta tipoMoto: TipoMotocicleta.values()) {
                            System.out.println("-> "+tipoMoto.getDescripcion());
                        }
                        opcionModelo = entrada.nextLine();
                    }
                }
                vehiculo = new Motocicleta(indice, marca, modelo, anio, nuevo, mantenimientoPreventivo, color, tipoMotocicletaEnum);
                break;
            case 2:
                for (TipoAutomovil tipoAuto: TipoAutomovil.values()) {
                    System.out.println("-> "+tipoAuto.getDescripcion());
                }
                opcionModelo = entrada.nextLine();
                TipoAutomovil tipoAutomovilEnum = null;
                while(!valido){
                    try {
                        tipoAutomovilEnum = TipoAutomovil.valueOf(opcionModelo.trim().toUpperCase());
                        valido = true;
                    } catch (IllegalArgumentException e){
                        System.out.println("El modelo indicado no corresponde, ingrese nuevamente de los que figuran en" +
                                " la lista");
                        for (TipoAutomovil tipoAuto: TipoAutomovil.values()) {
                            System.out.println("-> "+tipoAuto.getDescripcion());
                        }
                        opcionModelo = entrada.nextLine();
                    }
                }
                vehiculo = new Automovil(indice, marca, modelo, anio, nuevo, mantenimientoPreventivo, color, tipoAutomovilEnum);
                break;
            case 3:
                for (TipoCamioneta tipoCamioneta: TipoCamioneta.values()) {
                    System.out.println("-> "+tipoCamioneta.getDescripcion());
                }
                opcionModelo = entrada.nextLine();
                TipoCamioneta tipoCamionetaEnum = null;
                while(!valido){
                    try {
                        tipoCamionetaEnum = TipoCamioneta.valueOf(opcionModelo.trim().toUpperCase());
                        valido = true;
                    } catch (IllegalArgumentException e){
                        System.out.println("El modelo indicado no corresponde, ingrese nuevamente de los que figuran en" +
                                " la lista");
                        for (TipoCamioneta tipoCamioneta: TipoCamioneta.values()) {
                            System.out.println("-> "+tipoCamioneta.getDescripcion());
                        }
                        opcionModelo = entrada.nextLine();
                    }
                }
                vehiculo = new Camioneta(indice, marca, modelo, anio, nuevo, mantenimientoPreventivo, color, tipoCamionetaEnum);
                break;
            default:
                System.out.println("Opción no válida. Por favor, intente de nuevo.");
                break;
        }
        return vehiculo;
    }

    private static boolean ingresoBooleanos() {
        boolean valido = false;
        boolean booleano = false;
        String siNo;
        while (!valido) {
            siNo = entrada.nextLine();

            if(siNo.equalsIgnoreCase("Si") || siNo.equalsIgnoreCase("No")) {
                if (siNo.equalsIgnoreCase("Si")){
                    booleano = true;
                }
                valido = true;
            } else {
                System.out.println("Error: Debe ingresar una opción válida");
                System.out.println("Es un vehiculo nuevo? Ingrese Si o No");
            }
        }
        return booleano;
    }

    private static int ingresoEntero() {
        boolean valido = false;
        int numero = 0;
        while (!valido) {
            String num = entrada.nextLine();
            try {
                numero = Integer.parseInt(num.trim());
                if(numero > 0){
                    valido = true;
                } else{
                    System.out.println("Error: Debe ingresar un número de año válido");
                    System.out.println("Ingrese el año:");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un número válido");
                System.out.println("Ingrese el año:");
            }
        }
        return numero;
    }
}