package software.ulpgc.katas;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Student student = new Student("Carlos", LocalDate.of(2004, 11, 15));
        System.out.println(student);
        System.out.println("Age: " + student.age());
        System.out.println("Adult: " + student.isAdult());
    }
}
