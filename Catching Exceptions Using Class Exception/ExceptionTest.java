import java.io.IOException;
import static java.lang.System.out;

public class ExceptionTest {

    public static void main(String[] args) {

        ExceptionATestFn ();
        ExceptionBTestFn ();
        ExceptionCTestFn ();
        NullPointerExceptionTestFn ();
        IOExceptionTestFn ();
    }

    private static void ExceptionATestFn () {

        String class_name = "";

        try {
            throw new ExceptionA("Thrown explicitly Type Exception A");
        }
        catch (Exception e) {
            out.printf ("%n%s%n%s%n",e,e.getMessage());
            class_name = e.getClass().getName();
        }
        finally {
            out.printf("%s%n",class_name + " caught by super type Exception");
        }
    }

    private static void ExceptionBTestFn () {

        String class_name = "";

        try {
            throw new ExceptionB("Thrown explicitly type Exception B");
        }
        catch (Exception e) {
            out.printf ("%n%s%n%s%n",e,e.getMessage());
            class_name =  e.getClass().getName();
        }
        finally {
            out.printf("%s%n",class_name + " caught by super type Exception");
        }
    }

    private static void ExceptionCTestFn () {

        String class_name = "";

        try {
            throw new ExceptionC("Thrown explicitly type Exception C");
        }
        catch (Exception e) {
            out.printf ("%n%s%n%s%n",e,e.getMessage());
            class_name =  e.getClass().getName();
        }
        finally {
            out.printf("%s%n",class_name + " caught by super type Exception");
        }
    }

    private static void NullPointerExceptionTestFn () {

        String class_name = "";

        try {
            throw new NullPointerException("Thrown NullPointerException");
        }
        catch (Exception e) {
            out.printf ("%n%s%n%s%n",e,e.getMessage());
            class_name =  e.getClass().getName();
        }
        finally {
            out.printf("%s%n", class_name + " caught by super type Exception");
        }
    }

    private static void IOExceptionTestFn () {

        String class_name = "";

        try {
            throw new IOException("Thrown IOException");
        }
        catch (Exception e) {
            out.printf ("%n%s%n%s%n",e,e.getMessage());
            class_name =  e.getClass().getName();
        }
        finally {
            out.printf("%s%n", class_name + " caught by super type Exception");
        }
    }
}
