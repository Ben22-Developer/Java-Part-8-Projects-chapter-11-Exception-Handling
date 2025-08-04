import java.util.InputMismatchException;
import java.util.Scanner;

import static java.lang.System.err;
import static java.lang.System.out;

public class UserInput {

    protected static Scanner input = new Scanner(System.in);
    private static int continue_loop = Integer.MAX_VALUE;

    public static int continuePeopleInsert () {

        int user_input;

        user_input = 0;

        do {

            try {
                out.printf("%n%s%n%s: ","Press any number to continue inserting the people\nPress 0 to stop the process!","Press");
                user_input = input.nextInt();
            }
            catch (InputMismatchException e) {
                err.printf("%n%s%n", "You may have entered a non numerical character!");
                user_input = continue_loop;
                input.nextLine();
            }
        }
        while (user_input == continue_loop);


        return user_input;
    }

    public static int insertPersonAge (String name) throws Exception {
        name = getPersonFirstName(name);
        out.printf("%s","Enter "+name+"'s age: ");
        int person_age = input.nextInt();
        return person_age;
    }

    private static String getPersonFirstName (String name) {

        StringBuilder first_name;
        first_name = new StringBuilder();

        for (int i = 0; i < name.length(); i++) {

            if (String.valueOf(name.charAt(i)).equals(" ")) {
                break;
            }
            first_name.append(String.valueOf(name.charAt(i)));
        }

        return first_name.toString();
    }

    public static String insertPersonName () {
        input.nextLine();
        out.printf("%n%s","Enter the person's name: ");
        String person_name = input.nextLine();
        return person_name;
    }
}
