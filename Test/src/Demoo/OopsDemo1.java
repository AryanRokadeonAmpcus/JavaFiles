package Demoo;

public class OopsDemo1 {
    private String name;
    private int age;

    void setName(String name) {
        this.name = name;
    }

    void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }


    public static void main(String[] args) {

        OopsDemo1 D1 = new OopsDemo1();

        D1.setAge(22);
        D1.setName("Aryan");

        System.out.println("The name is : "+D1.getName());
        System.out.println("The age is : "+D1.getAge());
    }
}