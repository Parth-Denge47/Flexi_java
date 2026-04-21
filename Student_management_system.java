class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    String prn;
    int year;
    String section;
    int semester;
    double gpa;

    Student(String name, int age, String prn, int year, String section, int semester, double gpa) {
        super(name, age);
        this.prn = prn;
        this.year = year;
        this.section = section;
        this.semester = semester;
        this.gpa = gpa;
    }

    void displayStudent() {
        displayPerson();
        System.out.println("PRN: " + prn);
        System.out.println("Year: " + year);
        System.out.println("Section: " + section);
        System.out.println("Semester: " + semester);
        System.out.println("GPA: " + gpa);
    }
}

class GraduateStudent extends Student {
    String specialization;
    String degree;

    GraduateStudent(String name, int age, String prn, int year, String section,
                    int semester, double gpa, String specialization, String degree) {

        super(name, age, prn, year, section, semester, gpa);
        this.specialization = specialization;
        this.degree = degree;
    }

    void displayGraduateStudent() {
        displayStudent();
        System.out.println("Specialization: " + specialization);
        System.out.println("Degree: " + degree);
    }
}

public class Main {
    public static void main(String[] args) {

        GraduateStudent s1 = new GraduateStudent(
                "Parth",
                20,
                "SIT2025001",
                2,
                "A",
                4,
                8.7,
                "Cybersecurity",
                "B.Tech"
        );

        System.out.println("------ Student Details ------");
        s1.displayGraduateStudent();
    }
}