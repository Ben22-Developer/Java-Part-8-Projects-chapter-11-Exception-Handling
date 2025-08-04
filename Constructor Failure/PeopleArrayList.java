import java.util.ArrayList;

public class PeopleArrayList<E extends Person> extends ArrayList<E> {

    @Override
    public String toString () {

        StringBuilder people_list;
        people_list = new StringBuilder();

        people_list.append(String.format("%35S%n%s%n%n","The people Inserted","---------------------------------------------------------------"));

        for (int i = 0; i < this.size(); i++) {
            people_list.append((i + 1)+". "+ this.get(i).toString() + "\n");
        }

        return people_list.toString();
    }
}
