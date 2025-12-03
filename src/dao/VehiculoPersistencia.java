package dao;

import dominio.Vehiculo;

import java.io.*;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import java.util.function.Function;

public class VehiculoPersistencia<T extends Vehiculo> {
    private static final String ARCHIVO = "vehiculos.txt";
    private static final String ARCHIVO_COLA = "cola_vehiculos_usados.txt";

    private final Function<String, T> parseFunction;

    public VehiculoPersistencia(Function<String, T> parseFunction) {
        this.parseFunction = parseFunction;
    }

    // CREATE - Agregar un nuevo vehículo
    public void agregar(T vehiculo) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARCHIVO, true))) {
            writer.write(vehiculo.toCSV());
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Error al agregar el vehículo: " + e.getMessage());
            throw e;
        }
        System.out.println("Vehículo agregado correctamente a los registros generales");
    }

    // READ - Leer todos los vehículos
    public List<T> leerTodos() throws IOException {
        List<T> vehiculos = new ArrayList<>();
        File file = new File(ARCHIVO);

        if (!file.exists()) {
            return vehiculos; // Retorna lista vacía si no existe el archivo
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    vehiculos.add(parseFunction.apply(linea));
                }
            }
        }
        return vehiculos;
    }

    // READ - Buscar por ID
    public T buscarPorId(int id) throws IOException {
        List<T> vehiculos = leerTodos();
        for (T v : vehiculos) {
            if (v.getId() == id) {
                return v;
            }
        }
        return null;
    }

    // UPDATE - Modificar un vehículo
    public boolean modificar(T vehiculoModificado) throws IOException {
        List<T> vehiculos = leerTodos();
        boolean encontrado = false;

        for (int i = 0; i < vehiculos.size(); i++) {
            if (vehiculos.get(i).getId() == vehiculoModificado.getId()) {
                vehiculos.set(i, vehiculoModificado);
                encontrado = true;
                break;
            }
        }

        if (encontrado) {
            guardarTodos(vehiculos);
            System.out.println("Vehículo modificado correctamente");
        } else {
            System.out.println("Vehículo no encontrado");
        }

        return encontrado;
    }

    // DELETE - Eliminar un vehículo
    public void eliminar(int id) throws IOException {
        List<T> vehiculos = leerTodos();
        boolean eliminado = false;

        for (int i = 0; i < vehiculos.size(); i++) {
            if (vehiculos.get(i).getId() == id) {
                vehiculos.remove(i);
                eliminado = true;
                break;
            }
        }

        if (eliminado) {
            guardarTodos(vehiculos);
            System.out.println("Vehículo eliminado correctamente");
        } else {
            System.out.println("Vehículo no encontrado");
        }
    }

    // Método auxiliar para reescribir todo el archivo
    private void guardarTodos(List<T> vehiculos) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARCHIVO))) {
            for (T v : vehiculos) {
                writer.write(v.toCSV());
                writer.newLine();
            }
        }
    }

    // Generar nuevo ID automático
    public int generarNuevoId() throws IOException {
        List<T> vehiculos = leerTodos();
        if (vehiculos.isEmpty()) {
            return 1;
        }

        int maxId = 0;
        for (T v : vehiculos) {
            if (v.getId() > maxId) {
                maxId = v.getId();
            }
        }
        return maxId + 1;
    }

    // Guardar Queue a archivo TXT (mantiene el orden)
    public void agregarColaUsados(T vehiculo) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARCHIVO_COLA, true))) {
            writer.write(vehiculo.toCSV());
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Error al agregar el vehículo: " + e.getMessage());
            throw e;
        }
        System.out.println("Vehículo agregado correctamente a la cola de usados");
    }

    public void eliminarColaUsados() throws IOException {
        File file = new File(ARCHIVO_COLA);
        if (file.exists()) {
            if (file.delete()) {
                System.out.println("Archivo de cola de vehículos usados eliminado correctamente");
            } else {
                System.err.println("No se pudo eliminar el archivo de cola de vehículos usados");
            }
        } else {
            System.out.println("El archivo de cola de vehículos usados no existe");
        }
    }

    // Cargar Queue desde archivo TXT (respeta el orden)
    public Queue<T> cargarColaUsados() throws IOException {
        Queue<T> cola = new LinkedList<>();
        File file = new File(ARCHIVO_COLA);

        if (!file.exists()) {
            return cola; // Retorna cola vacía si no existe
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(ARCHIVO_COLA))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    cola.offer(parseFunction.apply(linea)); // offer mantiene el orden
                }
            }
        }
        System.out.println("Cola cargada desde archivo");
        return cola;
    }
}