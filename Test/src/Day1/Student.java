package Day1;

public class Student {
    public String name;
    public int marks;
    public int id;



    void display () {
        System.out.println("id : " + id);
        System.out.println("name : "+ name);
        System.out.println("marks : "+ marks);
}

    public static void main(String[] args) {

        Student s1 = new Student();
        s1.marks = 94;
        s1.id = 101;
        s1.name = "Shailesh";

        s1.display();
    }
}

