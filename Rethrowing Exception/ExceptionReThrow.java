public class ExceptionReThrow {

    public static void main(String[] args) {

        try {
            someMethod();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void someMethod () throws Exception {
        try {
            someMethod2();
        }
        catch (Exception e) {
            throw e;
        }
    }

    private static void someMethod2 () throws Exception {
        throw new Exception("Exception thrown in someMethod2 function");
    }
}
