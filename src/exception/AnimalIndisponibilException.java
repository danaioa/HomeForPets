package exception;

public class AnimalIndisponibilException extends Exception {
    public AnimalIndisponibilException() {
        super("Animalul nu este disponibil pentru adoptie.");
    }
}