// Base class Person
class Person {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    final void universityPolicy() {
        System.out.println("University Policy: All students and staff must adhere to the university's rules and regulations.");
    }
}

// Student class
class Student extends Person {
    String courseName;

    public Student(String name, int age, String courseName) {
        super(name, age);
        this.courseName = courseName;
    }

    void assignCourse(String courseName) {
        this.courseName = courseName;
        System.out.println("Assigned course: " + courseName);
    }

    void assignCourse(String courseName, int credits) {
        this.courseName = courseName;
        System.out.println("Assigned course: " + courseName + " with " + credits + " credits");
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Course Name: " + courseName);
    }

    boolean isEligibleForScholarship(double gpa) {
        return gpa >= 3.5;
    }
}

// ResearchStudent class
class ResearchStudent extends Student {
    String researchTopic;

    public ResearchStudent(String name, int age, String courseName, String researchTopic) {
        super(name, age, courseName);
        this.researchTopic = researchTopic;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Research Topic: " + researchTopic);
    }
}

// Teacher class
class Teacher extends Person {
    String subject;

    public Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    void assignCourse(String courseName) {
        System.out.println("Assigned course: " + courseName + " to teach " + subject);
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Subject: " + subject);
    }
}

public class Main {
    public static void main(String[] args) {
        Student student = new Student("John Doe", 20, "BSc Computer Science");
        student.universityPolicy();
        student.displayInfo();
        student.assignCourse("Data Structures");
        student.assignCourse("Algorithms", 3);
        System.out.println("Eligible for scholarship: " + student.isEligibleForScholarship(3.7));

        ResearchStudent researchStudent = new ResearchStudent("Jane Doe", 25, "MSc Computer Science", "Artificial Intelligence");
        researchStudent.universityPolicy();
        researchStudent.displayInfo();

        Teacher teacher = new Teacher("Mr. Smith", 35, "Computer Science");
        teacher.universityPolicy();
        teacher.displayInfo();
        teacher.assignCourse("Data Structures");
    }
}