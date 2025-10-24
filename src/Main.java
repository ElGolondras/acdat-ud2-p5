import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class Main {
    public static void main(String[] args) {
        /*
        TODO:
        1. Leer el archivo "personas.csv" usando un BufferedReader.
        2. Saltar la primera línea del archivo (la cabecera).
        3. Por cada línea leída, crear un objeto Persona usando su constructor que recibe una cadena CSV.
        4. Guardar cada Persona en una lista (ArrayList).
        5. Imprimir en consola los datos de todas las personas almacenadas en la lista.
        */

        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader("Archivo.csv"));
            int lineaActual = 2;

            while (reader != null) {
                try {
                    String linea = reader.readLine();
                    if (linea == null) {
                        break;
                    }
                    Persona persona = new Persona(linea);
                    System.out.println("Persona en línea " + lineaActual + ": " + persona.getNombre() + " " + persona.getApellido() + ", Edad: " + persona.getEdad() + ", Email: " + persona.getEmail() + ", Teléfono: " + persona.getTelefono());
                    lineaActual++;
                } catch (Exception e) {
                    System.out.println("Error al procesar la línea " + lineaActual + ": " + e.getMessage());
                    lineaActual++;
                }
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }






        /*
        TODO:
        (Opcional) Divide las funcionalidades del main() en métodos y crea un método que pueda pedir datos por
        terminal y almacenarlos en el fichero CSV.
         */
    }
}
