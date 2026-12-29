package software.ulpgc.katas;

import java.time.LocalDate;

public class Main
{

    public static void main(String[] args) {
        Person person = new Person("Lucia", LocalDate.of(2005, 3, 2));
        System.out.println(person);
        System.out.println("Age: " + person.age());
    }

}
