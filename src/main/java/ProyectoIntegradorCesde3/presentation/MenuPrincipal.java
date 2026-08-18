package ProyectoIntegradorCesde3.presentation;

import ProyectoIntegradorCesde3.Infrastructure.persistence.InMemoryCourseRepository;
import ProyectoIntegradorCesde3.Infrastructure.persistence.InMemoryStudentRepository;
import ProyectoIntegradorCesde3.application.dto.CourseDTO;
import ProyectoIntegradorCesde3.application.dto.StudentDTO;
import ProyectoIntegradorCesde3.application.service.CourseService;
import ProyectoIntegradorCesde3.application.service.StudentService;
import ProyectoIntegradorCesde3.application.service.impl.CourseServiceImpl;
import ProyectoIntegradorCesde3.application.service.impl.StudentServiceImpl;

import java.time.LocalDate;
import java.util.Scanner;

public class MenuPrincipal {

    private static final Scanner scanner = new Scanner(System.in);

    private static final StudentService studentService = new StudentServiceImpl(new InMemoryStudentRepository());
    private static final CourseService courseService = new CourseServiceImpl(new InMemoryCourseRepository());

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
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String firstName = scanner.nextLine();
                    System.out.print("Apellido: ");
                    String lastName = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    StudentDTO newStudent = new StudentDTO(null, firstName, lastName, email, LocalDate.now());
                    StudentDTO savedStudent = studentService.create(newStudent);
                    System.out.println("✅ Estudiante creado con ID: " + savedStudent.getId());
                    break;

                case 2:
                    System.out.println("\n--- LISTA DE ESTUDIANTES ---");
                    studentService.findAll().forEach(s ->
                            System.out.println("ID: " + s.getId() + " | " + s.getFirstName() + " " + s.getLastName() + " | Email: " + s.getEmail())
                    );
                    break;

                case 3:
                    System.out.print("Ingrese ID a eliminar: ");
                    Long idDelete = (long) leerEntero();
                    studentService.delete(idDelete);
                    System.out.println("✅ Estudiante eliminado.");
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
            scanner.nextLine(); // Limpiar el buffer de texto

            switch (opcion) {
                case 1:
                    System.out.print("Código del curso: ");
                    String code = scanner.nextLine();
                    System.out.print("Nombre del curso: ");
                    String name = scanner.nextLine();
                    System.out.print("Descripción: ");
                    String desc = scanner.nextLine();
                    System.out.print("Capacidad Máxima: ");
                    int capacity = leerEntero();

                    CourseDTO newCourse = new CourseDTO(null, code, name, desc, capacity);
                    CourseDTO savedCourse = courseService.create(newCourse);
                    System.out.println("✅ Curso creado con ID: " + savedCourse.getId());
                    break;

                case 2:
                    System.out.println("\n--- LISTA DE CURSOS ---");
                    courseService.findAll().forEach(c ->
                            System.out.println("ID: " + c.getId() + " | Código: " + c.getCode() + " | Nombre: " + c.getName() + " | Capacidad: " + c.getMaxCapacity())
                    );
                    break;

                case 3:
                    System.out.print("Ingrese ID a eliminar: ");
                    Long idDelete = (long) leerEntero();
                    courseService.delete(idDelete);
                    System.out.println("✅ Curso eliminado.");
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