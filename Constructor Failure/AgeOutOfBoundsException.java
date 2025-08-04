public class AgeOutOfBoundsException extends IllegalArgumentException {

    public AgeOutOfBoundsException () {
        super();
    }

    public AgeOutOfBoundsException (String message) {
        super(message);
    }

    public AgeOutOfBoundsException (Throwable object) {
        super(object);
    }

    public AgeOutOfBoundsException (String message, Throwable object) {
        super(message, object);
    }
}
