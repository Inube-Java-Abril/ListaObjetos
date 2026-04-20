import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Clase principal el proyecto que muestra el uso de Lista de objetos en Java
 * @version 1.0
 * @author uriel
 */
public class Main {
  /**
   * Método principal de la aplicación
   * @param args - Argumentos de línea de comandos (no se usa en esta aplicación)
   */

  public static void main(String[] args) {

    // === Ejemplo de Listas con Objetos ===

    // Crear lista de clientes
    List<Cliente> clientes = new ArrayList<>();
    clientes.add(new Cliente("Carlos", 30, "Ciudad de México"));
    clientes.add(new Cliente("Ana", 25, "Guadalajara"));
    clientes.add(new Cliente("Pedro", 40, "Monterrey"));
    clientes.add(new Cliente("Lucía", 35, "Guadalajara"));
    clientes.add(new Cliente("Andrés", 28, "Ciudad de México"));

    System.out.println("Lista de clientes:");
    clientes.forEach(System.out::println);

    // Filtrar clientes por ciudad
    System.out.println("\nClientes de Guadalajara:");
    clientes.stream()
        .filter(c -> c.getCiudad().equals("Guadalajara"))
        .forEach(System.out::println);

    // Ordenar clientes por edad
    System.out.println("\nClientes ordenados por edad (menor a mayor):");
    clientes.stream()
        //.sorted(Comparator.comparingInt(c -> c.getEdad()))
        .sorted(Comparator.comparingInt(Cliente::getEdad))
        .forEach(System.out::println);

    // Obtener solo nombres en una nueva lista
    List<String> nombres = clientes.stream()
        //.map(c-> c.getNombre())
        .map(Cliente::getNombre)
        //.collect(Collectors.toList());
        .toList();
    System.out.println("\nLista de nombres: " + nombres);

    // Buscar el cliente más joven
    clientes.stream()
        .min(Comparator.comparingInt(Cliente::getEdad))
        .ifPresent(c -> System.out.println("\nCliente más joven: " + c));

    // Buscar el cliente más grande
    clientes.stream()
        .max(Comparator.comparingInt(Cliente::getEdad))
        .ifPresent(c -> System.out.println("Cliente con más edad: " + c));

    // Contar cuántos clientes son de CDMX
    long cdmxCount = clientes.stream()
        .filter(c -> c.getCiudad().equals("Ciudad de México"))
        .count();
    System.out.println("\nNúmero de clientes en CDMX: " + cdmxCount);

    // Crear lista inmutable
    List<Cliente> clientesInmutables = List.copyOf(clientes);
    System.out.println("\nLista inmutable creada con List.copyOf()");

  }

}