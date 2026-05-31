package exception;

public class EntitateNegasitaException extends Exception {
    public EntitateNegasitaException() {
        super("Entitatea cautata nu a fost gasita.");
    }
}