import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestorAcademico gestor = new GestorAcademico();
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n=== SISTEMA ACADÉMICO ===");
            System.out.println("1. Inscribir Alumno");
            System.out.println("2. Listar Alumnos");
            System.out.println("3. Buscar Alumno por Carnet");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            int opcion = 0;
            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número válido.");
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Ingrese Carnet: ");
                    String carnet = scanner.nextLine();
                    
                    double promedio = 0;
                    try {
                        System.out.print("Ingrese Promedio: ");
                        promedio = Double.parseDouble(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Promedio inválido.");
                        break; 
                    }

                    Alumno nuevo = new Alumno(nombre, carnet, promedio);
                    if (gestor.inscribirAlumno(nuevo)) {
                        System.out.println("¡Alumno inscrito exitosamente!");
                    } else {
                        System.out.println("Error: Ya existe un alumno con el carnet " + carnet);
                    }
                    break;

                case 2:
                    gestor.listarAlumnos();
                    break;

                case 3:
                    System.out.print("Ingrese el carnet a buscar: ");
                    String busqueda = scanner.nextLine();
                    Alumno encontrado = gestor.buscarPorCarnet(busqueda);
                    
                    if (encontrado != null) {
                        System.out.println("Alumno Encontrado: " + encontrado);
                    } else {
                        System.out.println("Alumno no encontrado.");
                    }
                    break;

                case 4:
                    System.out.println("Saliendo del sistema...");
                    continuar = false;
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        }
        scanner.close();
    }
}