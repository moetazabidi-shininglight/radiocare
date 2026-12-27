public class InvalidChoiceException extends Exception{
    public InvalidChoiceException() {
        super("Choix invalide!");
    }
    public InvalidChoiceException(String message) {
        super(message);
    }
}
