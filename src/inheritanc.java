class Anima {
    void eat() {
        System.out.println("This animal eats food.");
    }
}

// Dog inherits from Animal
class Do extends Anima {
    void bark() {
        System.out.println("The dog barks.");
    }
}
public class inheritanc {
    public static void main(String[] args) {
        Do myDog = new Do();
        myDog.eat();   // inherited method
        myDog.bark();  // own method
    }
}
