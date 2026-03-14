import java.util.Scanner;

abstract class Person {

    private String name;
    private int age;

    public Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    abstract void displayInfo();
}

class Student extends Person {

    private String studentID;
    private String course;

    public Student(String name, int age, String studentID, String course){
        super(name, age);
        this.studentID = studentID;
        this.course = course;
    }

    void displayInfo(){
        System.out.println("Student Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Student ID: " + studentID);
        System.out.println("Course: " + course);
    }
}

class Course {

    private String courseName;
    private String courseCode;

    public Course(String courseName, String courseCode){
        this.courseName = courseName;
        this.courseCode = courseCode;
    }

    public void displayCourse(){
        System.out.println("Course Name: " + courseName);
        System.out.println("Course Code: " + courseCode);
    }
}

public class Main {

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.println("===== Student Management System =====");

        System.out.print("Enter student name: ");
        String name = input.nextLine();

        System.out.print("Enter age: ");
        int age = input.nextInt();
        input.nextLine();

        System.out.print("Enter student ID: ");
        String id = input.nextLine();

        System.out.print("Enter course: ");
        String course = input.nextLine();

        Student s1 = new Student(name, age, id, course);

        System.out.println("\nStudent Information");
        System.out.println("-------------------");

        s1.displayInfo();
    }
}
