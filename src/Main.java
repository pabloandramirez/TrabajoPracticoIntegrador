import dominio.*;
import enums.TipoAutomovil;
import enums.TipoCamioneta;
import enums.TipoMotocicleta;

import java.time.LocalDateTime;
import java.util.*;

public class Main {
    static Scanner entrada = new Scanner(System.in);
    Taller taller = new Taller();
    public static List<Vehiculo> vehiculosNuevosRegistrados = new ArrayList<>();
    public static Queue<Vehiculo> vehiculosUsadosRegistrados = new LinkedList<>();
    public static void main(String[] args) throws InterruptedException {
        int opcion;
        System.out.println("Sistema de registro, servicios de Taller y Lavado de vehículos");
        do {
            System.out.println("--------Ingrese un número para la operación que quiere realizar--------");
            System.out.println("1 -> Registrar un vehículo");
            System.out.println("2 -> Realizar servicio técnico a un vehículo");
            System.out.println("3 -> Realizar lavado a un vehículo");
            System.out.println("4 -> Salir");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Ha seleccionado registrar un vehículo");
                    registrarVehiculo();
                    break;
                case 2:
                    System.out.println("Ha seleccionado realizar servicio técnico a un vehículo");
                    // Lógica para servicio técnico
                    break;
                case 3:
                    System.out.println("Ha seleccionado realizar lavado a un vehículo");

                    break;
                case 4:
                    System.out.println("Saliendo del sistema...");
                    Thread.sleep(4000);
                    System.out.println("\n");
                    break;
                default:
                    System.out.println("Opción no válida. Por favor, intente de nuevo.");
            }
        } while (opcion != 4);
        entrada.close();
        System.out.println("Ha salido del sistema. ¡Hasta luego!");
    }

    private static void registrarVehiculo() throws InterruptedException {
        int opcion;
        do {
            System.out.println("--------Ingrese un número para el tipo de vehiculo que quiere ingresar--------");
            System.out.println("1 -> Motovehiculo");
            System.out.println("2 -> Automovil");
            System.out.println("3 -> Camioneta");
            System.out.println("4 -> Volver al menu anterior");
            opcion = entrada.nextInt();
            entrada.nextLine();
            String tipoVehiculo="";

            switch (opcion) {
                case 1:
                    System.out.println("Ha seleccionado registrar una motocicleta");
                    tipoVehiculo = "la motocicleta";
                    registrarVehiculoEspecifico(opcion, tipoVehiculo);
                    break;
                case 2:
                    System.out.println("Ha seleccionado registrar un automovil");
                    tipoVehiculo = "el automovil";
                    registrarVehiculoEspecifico(opcion, tipoVehiculo);
                    break;
                case 3:
                    System.out.println("Ha seleccionado registrar una camioneta");
                    tipoVehiculo = "la camioneta";
                    registrarVehiculoEspecifico(opcion, tipoVehiculo);
                    break;
                case 4:
                    System.out.print("Volviendo al menu anterior...");
                    Thread.sleep(4000);
                    System.out.println("\n");
                    break;
                default:
                    System.out.println("Opción no válida. Por favor, intente de nuevo.");
                    break;
            }
        } while (opcion != 4);
    }

    private static void registrarVehiculoEspecifico(int opcion, String tipoVehiculo) throws InterruptedException {
        System.out.format("--------Ingrese los datos de %s a registrar--------", tipoVehiculo);
        System.out.println("\n");

        System.out.println("Ingrese la marca de "+tipoVehiculo);
        String marca = entrada.nextLine();
        System.out.println("Ingrese el modelo de "+tipoVehiculo);
        String modelo = entrada.nextLine();
        System.out.println("Ingrese el año");
        Integer anio= ingresoEnteros();
        Boolean nuevo = false;
        if (anio == LocalDateTime.now().getYear()){
            System.out.println("Es un vehiculo nuevo? Ingrese Si o No");
            nuevo = ingresoBooleanos();
        }
        System.out.println("Ingrese el color del vehículo");
        String color = entrada.nextLine();
        System.out.println("Ingrese el tipo de "+tipoVehiculo+ " de la lista de opciones");
        Vehiculo nuevoVehiculoRegistrado = crearVehiculo(marca, modelo, anio, nuevo, color, opcion);
        System.out.println("Registrando el vehiculo...");
        Thread.sleep(4000);
        System.out.println("Vehiculo: "+nuevoVehiculoRegistrado+", registrado con exito");
        if(nuevoVehiculoRegistrado.isNuevo()){
            vehiculosNuevosRegistrados.add(nuevoVehiculoRegistrado);
        } else{
            vehiculosUsadosRegistrados.offer(nuevoVehiculoRegistrado);
        }
    }

    private static Vehiculo crearVehiculo(String marca, String modelo, Integer anio,
                                      Boolean nuevo, String color, Integer opcion) {
        Boolean valido = false;
        Vehiculo vehiculo = null;
        String opcionModelo = "";
        switch (opcion){
            case 1:
                for (TipoMotocicleta tipoMoto: TipoMotocicleta.values()) {
                    System.out.println("-> "+tipoMoto.getDescripcion());
                }
                opcionModelo = entrada.nextLine();
                TipoMotocicleta tipoMotocicletaEnum = null;
                while(!valido){
                    try {
                        tipoMotocicletaEnum = TipoMotocicleta.valueOf(opcionModelo.toUpperCase());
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
                vehiculo = new Motocicleta(marca, modelo, anio, nuevo, color, tipoMotocicletaEnum);
                break;
            case 2:
                for (TipoAutomovil tipoAuto: TipoAutomovil.values()) {
                    System.out.println("-> "+tipoAuto.getDescripcion());
                }
                opcionModelo = entrada.nextLine();
                TipoAutomovil tipoAutomovilEnum = null;
                while(!valido){
                    try {
                        tipoAutomovilEnum = TipoAutomovil.valueOf(opcionModelo.toUpperCase());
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
                vehiculo = new Automovil(marca, modelo, anio, nuevo, color, tipoAutomovilEnum);
                break;
            case 3:
                for (TipoCamioneta tipoCamioneta: TipoCamioneta.values()) {
                    System.out.println("-> "+tipoCamioneta.getDescripcion());
                }
                opcionModelo = entrada.nextLine();
                TipoCamioneta tipoCamionetaEnum = null;
                while(!valido){
                    try {
                        tipoCamionetaEnum = TipoCamioneta.valueOf(opcionModelo.toUpperCase());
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
                vehiculo = new Camioneta(marca, modelo, anio, nuevo, color, tipoCamionetaEnum);
                break;
            default:
                System.out.println("Opción no válida. Por favor, intente de nuevo.");
                break;
        }
        return vehiculo;
    }

    private static Boolean ingresoBooleanos() {
        boolean valido = false;
        Boolean booleano = false;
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

    private static Integer ingresoEnteros() {
        boolean valido = false;
        Integer numero = 0;
        while (!valido) {
            String num = entrada.nextLine();
            try {
                numero = Integer.parseInt(num);
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un número válido");
                System.out.println("Ingrese el año:");
            }
        }
        return numero;
    }
}