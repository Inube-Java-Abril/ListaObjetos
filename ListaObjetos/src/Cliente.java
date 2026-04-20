/**
 * Clase cliente
 * @version 1.0
 * @author uriel
 */
public class Cliente {

  // Propiedades
  private String nombre;
  private int edad;
  private String ciudad;

  //Constructor
  public Cliente(String nombre, int edad, String ciudad) {
    this.nombre = nombre;
    this.edad = edad;
    this.ciudad = ciudad;
  }

  // Getters
  public String getNombre() {
    return nombre;
  }

  public int getEdad() {
    return edad;
  }

  public String getCiudad() {
    return ciudad;
  }

  // Sobrescribir toString para imprimir bien el objeto
  @Override
  public String toString() {
    return nombre + " (" + edad + " años, " + ciudad + ")";
  }

}
