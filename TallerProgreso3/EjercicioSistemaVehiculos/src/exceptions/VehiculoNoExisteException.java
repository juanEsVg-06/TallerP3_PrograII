package exceptions;

public class VehiculoNoExisteException extends RuntimeException {
    public VehiculoNoExisteException(String message) {
        super(message);
    }
}
