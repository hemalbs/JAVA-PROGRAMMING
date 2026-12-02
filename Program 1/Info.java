class Student {
    String name;
    String USN;

    Student(String n, String b) {
        name = n;
        USN = b;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("USN: " + USN);
    }
}

public class Info {
    public static void main(String[] args) {

        Student s1 = new Student("Hemanth", "092");
        Student s2 = new Student("Himesh", "095");
        Student s3 = new Student("Hruthik", "098");

        System.out.println("Student 1 = ");
        s1.display();

        System.out.println("\nStudent 2 = ");
        s2.display();

        System.out.println("\nStudent 3 = ");
        s3.display();

        System.out.println("\nHEMAL");
        System.out.println("1WN25CS091");
    }
}
