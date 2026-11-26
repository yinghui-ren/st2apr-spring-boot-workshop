package st2apr.workshop.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ProgrammerNotFoundException extends RuntimeException {
    public ProgrammerNotFoundException(Long id) {
        super("Programmer %d not found".formatted(id));
    }
}
