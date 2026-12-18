package Day1;

public class Employee {
    public int age;
    public int salary;
    public String name;
Employee(int age, int salary, String name){
        this.age = age;
        this.salary = salary;
        this.name = name;
    }
  void  display(){
      System.out.println("Name : "+name);
      System.out.println("Age : "+age);
      System.out.println("Salary : "+salary);
  }


    public static void main(String[] args) {

    Employee e1 = new Employee(23,20000, "Aryan");
    e1.display();
    }
}
