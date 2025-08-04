import static java.lang.System.err;
import static java.lang.System.out;

public class ExceptionTest {
    public static void main (String[] args) {

        try {
            reThrowException();
        }
        catch (ExceptionA e) {
            out.printf("%s%n","Back in main");
            out.println(e);
            e.printStackTrace();
        }
    }

    public static void reThrowException () throws ExceptionA {

        try {
            throw new ExceptionC("Exception C thrown");
        }
        catch (ExceptionA e) {
            out.printf("%s%n",e.getMessage());
            out.printf("%s%n","Exception re-thrown (1st time)");
            throw e;
        }
        finally {
        try {
            out.printf("%s","Trying to overwrite the exception\nBut I immediately catch it!\n");
            throw new Exception();
        }
        catch (Exception e) {
            out.printf("%s%n","Exception caught");
        }
        }
    }
}
