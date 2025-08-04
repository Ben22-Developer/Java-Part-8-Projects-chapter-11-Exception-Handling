public class ExceptionC extends ExceptionB{

    public ExceptionC () {
        super();
    }

    public ExceptionC (String message) {
        super(message);
    }

    public ExceptionC (Throwable object) {
        super(object);
    }

    public ExceptionC (String message, Throwable object) {
        super(message, object);
    }
}
