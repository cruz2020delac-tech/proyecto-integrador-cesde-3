package proyectointegradorcesde3.Validation;
import org.springframework.stereotype.Component;
import proyectointegradorcesde3.domain.exception.BusinessException;


@Component
public class DomainValidator {

    public void validateNotNull(Object object, String message) {
        if (object == null) {
            throw new BusinessException(message);
        }
    }

    public void validateStringNotEmpty(String value, String message) {
        if (value == null || value.trim().isEmpty()) {
            throw new BusinessException(message);
        }
    }

    public void validatePositiveNumber(Number number, String message) {
        if (number == null || number.doubleValue() <= 0) {
            throw new BusinessException(message);
        }
    }
}