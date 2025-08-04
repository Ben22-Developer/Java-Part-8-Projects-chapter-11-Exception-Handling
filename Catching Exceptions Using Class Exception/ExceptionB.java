public class ExceptionB extends ExceptionA {

    public ExceptionB () {
        super();
    }

    public ExceptionB (String message) {
        super(message);
    }

    public ExceptionB (Throwable object) {
        super(object);
    }

    public ExceptionB (String message, Throwable object) {
        super(message, object);
    }
}
