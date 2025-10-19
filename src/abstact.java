abstract class Shape {
    abstract void draw(); // Abstract method (no body)

    void info() {
        System.out.println("This is a shape.");
    }
}

class Circle extends Shape {
    void draw() {
        System.out.println("Drawing a circle.");
    }
}

public class abstact {
    public static void main(String[] args) {
        Circle c = new Circle();
        c.draw();   // implemented abstract method
        c.info();   // inherited non-abstract method
    }
}
