package exceptions;

public class PersonaYaExisteException extends RuntimeException {
    public PersonaYaExisteException(String message) {
        super(message);
    }
}
