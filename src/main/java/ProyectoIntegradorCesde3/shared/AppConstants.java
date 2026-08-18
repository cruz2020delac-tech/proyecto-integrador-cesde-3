
package ProyectoIntegradorCesde3.shared;

public final class AppConstants {

    private AppConstants() {
        throw new UnsupportedOperationException("Esta es una clase de utilidades y no debe instanciarse.");
    }


    public static final String COURSE_NOT_FOUND_MSG = "Curso no encontrado con el ID: ";
    public static final String STUDENT_NOT_FOUND_MSG = "Estudiante no encontrado con el ID: ";
    public static final String EMAIL_ALREADY_EXISTS_MSG = "El correo electrónico ya está registrado: ";


    public static final int DEFAULT_COURSE_MAX_CAPACITY = 30;
}