class Student {
    String name;

    Student(String name) {
        this.name = name;
    }
}

public class Main {
    public static void main(String[] args) {

        int a = 10;
        int b = a;

        b = 20;

        System.out.println("Giá trị a: " + a);
        System.out.println("Giá trị b: " + b);

        Student s1 = new Student("An");
        Student s2 = s1;
        s2.name = "Bình";

        System.out.println("Tên s1: " + s1.name); // cũng đổi thành "Bình"
        System.out.println("Tên s2: " + s2.name); // "Bình"
    }
}