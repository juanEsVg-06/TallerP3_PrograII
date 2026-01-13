package abstractas.exceptions;

public class EmpleadoNoExisteException extends RuntimeException {
    public EmpleadoNoExisteException(String message) {
        super(message);
    }
}
