class Anim {
    void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

class Cat extends Anim {
    void makeSound() {
        System.out.println("Cat says: Meow");
    }
}
public class runtim {
    public static void main(String[] args) {
        Cat a = new Cat(); // Upcasting
        a.makeSound(); // Calls Cat's method (runtime polymorphism)
    }
}
