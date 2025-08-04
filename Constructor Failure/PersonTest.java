import static java.lang.System.err;
import static java.lang.System.out;
import javax.swing.JOptionPane;
import java.util.InputMismatchException;
import java.util.Scanner;

public class PersonTest {

    public static void main (String[] args) {

        int insert_ppl;
        PeopleArrayList<Person> people_inserted;

        insert_ppl = UserInput.continuePeopleInsert();
        people_inserted = new PeopleArrayList<>();

        insertPeople(people_inserted,insert_ppl);
        showInsertedPeople(people_inserted);
        out.printf("%n%s","Thank u for using our app!");
    }

    private static void insertPeople (PeopleArrayList<Person> people_inserted, int continue_insertion) {

        Person person;
        String name;
        int age;

        while (continue_insertion != 0) {
            try {
                name = UserInput.insertPersonName();
                age = UserInput.insertPersonAge(name);
                person = new Person(name, age);
                people_inserted.add(person);
                out.printf("%n%s%n%s%n%s","Insertion done successfully","The person's data: ",person);
            }
            catch (InputMismatchException e) {
                err.printf("%n%s%n%s%n", e, e.getMessage());
                UserInput.input.nextLine();
            }
            catch (Exception e) {
                err.printf("%n%s%n%s%n", e, e.getMessage());
            }
            finally {
                continue_insertion = UserInput.continuePeopleInsert();
            }
        }
    }

    private static void showInsertedPeople (PeopleArrayList<Person> people_inserted) {
        JOptionPane.showMessageDialog(null,people_inserted.toString());
    }
}
