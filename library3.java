
import java.util.ArrayList;

// ================= STUDENT CLASS =================

class Student {
    long ID;
    String Name;
    String Program;

    ArrayList<CourseOffering> offerings = new ArrayList<>();

    Student(long id, String name, String program) {
        ID = id;
        Name = name;
        Program = program;
    }

    void DisplayStudent() {
        System.out.println("Student ID: " + ID);
        System.out.println("Name: " + Name);
        System.out.println("Program: " + Program);
    }

    void EnrollCourse(CourseOffering offering) {
        offerings.add(offering);
        System.out.println(Name + " enrolled in " + offering.course.Title);
    }
}

// ================= COURSE CLASS =================

class Course {
    long ID;
    String Syllabus;
    String Title;
    String Credits;
    String Prerequisite;

    ArrayList<CourseOffering> offerings = new ArrayList<>();

    Course(long id, String syllabus, String title,
            String credits, String prerequisite) {

        ID = id;
        Syllabus = syllabus;
        Title = title;
        Credits = credits;
        Prerequisite = prerequisite;
    }

    void DisplayCourse() {
        System.out.println("Course ID: " + ID);
        System.out.println("Syllabus: " + Syllabus);
        System.out.println("Title: " + Title);
        System.out.println("Credits: " + Credits);
        System.out.println("Prerequisite: " + Prerequisite);
    }
}

// ================= INSTRUCTOR CLASS =================

class Instructor {
    long ID;
    String Name;
    String Department;
    String Title;

    ArrayList<CourseOffering> offerings = new ArrayList<>();

    Instructor(long id, String name, String department, String title) {
        ID = id;
        Name = name;
        Department = department;
        Title = title;
    }

    void DisplayInstructor() {
        System.out.println("Instructor ID: " + ID);
        System.out.println("Name: " + Name);
        System.out.println("Department: " + Department);
        System.out.println("Title: " + Title);
    }
}

// ================= COURSE OFFERING CLASS =================

class CourseOffering {
    long StudentID;
    long InstructorID;
    long CourseID;

    String Time;
    int SectionNo;
    long RoomId;
    int Year;
    String Semester;

    Student student;
    Instructor instructor;
    Course course;

    CourseOffering(Student student, Instructor instructor,
            Course course, String time, int sectionNo,
            long roomId, int year, String semester) {

        this.student = student;
        this.instructor = instructor;
        this.course = course;

        StudentID = student.ID;
        InstructorID = instructor.ID;
        CourseID = course.ID;

        Time = time;
        SectionNo = sectionNo;
        RoomId = roomId;
        Year = year;
        Semester = semester;

        student.offerings.add(this);
        instructor.offerings.add(this);
        course.offerings.add(this);
    }

    void DisplayOffering() {
        System.out.println("Student ID: " + StudentID);
        System.out.println("Instructor ID: " + InstructorID);
        System.out.println("Course ID: " + CourseID);
        System.out.println("Time: " + Time);
        System.out.println("Section: " + SectionNo);
        System.out.println("Room ID: " + RoomId);
        System.out.println("Year: " + Year);
        System.out.println("Semester: " + Semester);
    }
}

// ================= MAIN CLASS =================

public class library3 {
    public static void main(String[] args) {

        // Student Object
        Student s1 = new Student(
                101, "Abid", "Software Engineering");

        // Course Object
        Course c1 = new Course(
                201, "OOP, Java, Inheritance",
                "Object Oriented Programming",
                "3", "Programming Fundamentals");

        // Instructor Object
        Instructor i1 = new Instructor(
                301, "Rahim", "CSE", "Professor");

        // Course Offering Object
        CourseOffering co1 = new CourseOffering(
                s1, i1, c1,
                "10:00 AM", 1, 501, 2026, "FA");

        // Display Student
        System.out.println("\n--- STUDENT DETAILS ---");
        s1.DisplayStudent();

        // Display Course
        System.out.println("\n--- COURSE DETAILS ---");
        c1.DisplayCourse();

        // Display Instructor
        System.out.println("\n--- INSTRUCTOR DETAILS ---");
        i1.DisplayInstructor();

        // Display Course Offering
        System.out.println("\n--- COURSE OFFERING DETAILS ---");
        co1.DisplayOffering();

        // Enroll Student
        System.out.println("\n--- ENROLLMENT ---");
        s1.EnrollCourse(co1);
    }
}
