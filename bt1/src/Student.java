public class Student {
    int mssv;
    String name;
    static int totalStudent;

    public Student(int mssv, String name) {
        this.mssv = mssv;
        this.name = name;
        totalStudent++;
    }
    void displayInfo(){
        System.out.println("Name: "+name);
        System.out.println("MSSV: "+mssv);
    }
    public static void displayTotal(){
        System.out.println(totalStudent);
    }
}
