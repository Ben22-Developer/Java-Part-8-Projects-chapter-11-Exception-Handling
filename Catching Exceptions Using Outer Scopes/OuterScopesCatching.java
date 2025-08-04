import static java.lang.System.err;

public class OuterScopesCatching {

    public static void main(String[] args) throws Exception {

        int a = 0;
        do {
            try {
                if (a == 0) {
                    method(-12);
                }
                else {
                    method(12);
                }
            }
            catch (ArithmeticException e) {
                err.printf("%n%s",e);
            }
            finally {
                a ++;
            }
        }
        while (a < 2);
    }

    private static void method (int age) throws Exception {

        try {

            if (age < 0) {
                throw new IllegalArgumentException("Age must be positive not negative!");
            }

            int a = 18/0; // this error is to be handled out of this function scope!;
        }
        catch (IllegalArgumentException e) {
            err.printf("%n%s",e.getMessage());
        }
    }
}
