import java.util.*;
import java.util.stream.*;

class Student {
    String name;
    int marks;

    // Constructor
    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class filter16 {
    public static void main(String[] args) {

        List<Student> students = Arrays.asList(
                new Student("Amit", 75),
                new Student("Ravi", 55),
                new Student("Anil", 65),
                new Student("Vikas", 40),
                new Student("Ashok", 80)
        );

        // Filter students with marks > 60
        students.stream()
                .filter(s -> s.marks > 60)
                .forEach(s -> System.out.println(s.name + " : " + s.marks));
    }
}