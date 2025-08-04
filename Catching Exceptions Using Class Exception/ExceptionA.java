public class ExceptionA extends Exception {

    public ExceptionA () {
        super();
    }

    public ExceptionA (String message) {
        super(message);
    }

    public ExceptionA (Throwable object) {
        super(object);
    }

    public ExceptionA (String message, Throwable object) {
        super(message, object);
    }
}
