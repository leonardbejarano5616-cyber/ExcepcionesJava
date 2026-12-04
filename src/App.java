import java.util.Scanner;
import java.util.ArrayList;
import modelos.Persona;
import excepciones.EdadInvalidaException;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Persona> personas = new ArrayList<>();

        System.out.println("=== REGISTRO DE PERSONAS ===");
        System.out.println("Ingresa 5 personas. Se validara la edad automaticamente.\n");

        int registradas = 0;

        while (registradas < 5) {
            try {
                System.out.print("Nombre: ");
                String nombre = sc.nextLine();

                System.out.print("Edad: ");
                int edad = Integer.parseInt(sc.nextLine()); // puede lanzar NumberFormatException

                Persona p = new Persona(nombre, edad);     // puede lanzar EdadInvalidaException
                personas.add(p);
                registradas++;
                System.out.println("Registrado: " + p + "\n");

            } catch (NumberFormatException e) {
                System.out.println("Error: la edad debe ser un numero entero. Intenta de nuevo.\n");

            } catch (EdadInvalidaException e) {
                System.out.println("Error: " + e.getMessage() + " Intenta de nuevo.\n");

            } finally {
                // Se ejecuta siempre — útil para separar visualmente cada intento
                System.out.println("---");
            }
        }

        System.out.println("\n=== PERSONAS REGISTRADAS ===");
        for (Persona p : personas) {
            System.out.println(p);
        }

        // Calcular promedio de edad con manejo de excepción
        try {
            double promedio = calcularPromedio(personas);
            System.out.println("Promedio de edad: " + promedio);
        } catch (ArithmeticException e) {
            System.out.println("No se puede calcular el promedio: lista vacia.");
        }

        sc.close();
    }

    public static double calcularPromedio(ArrayList<Persona> lista) {
        if (lista.isEmpty()) {
            throw new ArithmeticException("Lista vacia.");
        }
        int suma = 0;
        for (Persona p : lista) {
            suma += p.getEdad();
        }
        return (double) suma / lista.size();
    }
}