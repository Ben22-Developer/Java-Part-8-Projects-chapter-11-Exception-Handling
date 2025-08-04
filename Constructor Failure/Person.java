public class Person {

    private String name;
    private int age;

    public Person (String name, int age) throws Exception {

        if (name.length() < 7) {
            throw new NameSizeUnderLimitException("The name's character must be greater or equal to 7 Name inserted: "+name);
        }

        if (age < 0) {
            throw new AgeOutOfBoundsException("The age must be greater or equal to 0");
        }

        this.name = name;
        this.age = age;
    }

    public String getName () {
        return name;
    }

    public int getAge () {
        return age;
    }

    @Override
    public String toString () {
        return String.format("%s%s%n%s%s",
                "Name: ",getName(),"Age: ",getAge());
    }
}
