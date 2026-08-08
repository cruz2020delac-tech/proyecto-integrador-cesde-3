package ProyectoIntegradorCesde3.presentation;

import java.util.Scanner;

public class MenúPrincipal {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Students");
            System.out.println("2. Courses");
            System.out.println("3. Enrollments");
            System.out.println("0. Exit");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    menuStudents();
                    break;
                case 2:
                    menuCourses();
                    break;
                case 3:
                    menuEnrollments();
                    break;
                case 0:
                    System.out.println("\nSaliendo del programa...");
                    break;
                default:
                    System.out.println("\nOpción no válida.");
            }
        } while (opcion != 0);

        scanner.close();
    }


    private static void menuStudents() {
        int opcion;
        do {
            System.out.println("\n--- GESTIÓN DE STUDENTS ---");
            System.out.println("1. Agregar Estudiante");
            System.out.println("2. Listar Estudiantes");
            System.out.println("3. Eliminar Estudiante");
            System.out.println("0. Volver al Menú Principal");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    System.out.println("\n[Students] -> Registrando estudiante...");
                    break;
                case 2:
                    System.out.println("\n[Students] -> Listando estudiantes...");
                    break;
                case 3:
                    System.out.println("\n[Students] -> Eliminando estudiante...");
                    break;
                case 0:
                    System.out.println("\nRegresando...");
                    break;
                default:
                    System.out.println("\nOpción no válida.");
            }
        } while (opcion != 0);
    }


    private static void menuCourses() {
        int opcion;
        do {
            System.out.println("\n--- GESTIÓN DE COURSES ---");
            System.out.println("1. Agregar Curso");
            System.out.println("2. Listar Cursos");
            System.out.println("3. Eliminar Curso");
            System.out.println("0. Volver al Menú Principal");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    System.out.println("\n[Courses] -> Registrando curso...");
                    break;
                case 2:
                    System.out.println("\n[Courses] -> Listando cursos...");
                    break;
                case 3:
                    System.out.println("\n[Courses] -> Eliminando curso...");
                    break;
                case 0:
                    System.out.println("\nRegresando...");
                    break;
                default:
                    System.out.println("\nOpción no válida.");
            }
        } while (opcion != 0);
    }


    private static void menuEnrollments() {
        int opcion;
        do {
            System.out.println("\n--- GESTIÓN DE ENROLLMENTS ---");
            System.out.println("1. Inscribir Estudiante");
            System.out.println("2. Listar Inscripciones");
            System.out.println("3. Cancelar Inscripción");
            System.out.println("0. Volver al Menú Principal");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    System.out.println("\n[Enrollments] -> Creando inscripción...");
                    break;
                case 2:
                    System.out.println("\n[Enrollments] -> Listando inscripciones...");
                    break;
                case 3:
                    System.out.println("\n[Enrollments] -> Cancelando inscripción...");
                    break;
                case 0:
                    System.out.println("\nRegresando...");
                    break;
                default:
                    System.out.println("\nOpción no válida.");
            }
        } while (opcion != 0);
    }


    private static int leerEntero() {
        while (!scanner.hasNextInt()) {
            System.out.println("Entrada inválida. Ingrese un número.");
            System.out.print("Intente de nuevo: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
}