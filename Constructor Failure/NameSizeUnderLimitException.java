public class NameSizeUnderLimitException extends IllegalArgumentException {

    public NameSizeUnderLimitException () {
        super();
    }

    public NameSizeUnderLimitException (String message) {
        super(message);
    }

    public NameSizeUnderLimitException (Throwable object) {
        super(object);
    }

    public NameSizeUnderLimitException (String message, Throwable object) {
        super(message, object);
    }
}
