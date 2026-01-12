package excepciones;

public class ContratosNoActivosException extends RuntimeException {
    public ContratosNoActivosException(String message) {
        super(message);
    }
}
