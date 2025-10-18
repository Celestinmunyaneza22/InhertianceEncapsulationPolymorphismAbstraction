class Employee {
    private int age;

    public void setAge(int a) {
        if (a >= 18 && a <= 65) {
            age = a;
        } else {
            System.out.println("Invalid age");
        }
    }

    public int getAge() {
        return age;
    }
}
public class Enpsvalidationlogic {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.setAge(30);
        System.out.println("Employee age: " + emp.getAge());

        emp.setAge(10); // Invalid
    }
}
