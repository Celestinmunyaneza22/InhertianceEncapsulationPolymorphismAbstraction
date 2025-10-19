
interface Printer {
    void print();
}

class InkjetPrinter implements Printer {
    public void print() {
        System.out.println("Inkjet printer printing...");
    }
}

class LaserPrinter implements Printer {
    public void print() {
        System.out.println("Laser printer printing...");
    }
}
public class multiinterfaceclass {
    public static void main(String[] args) {
        Printer p1 = new InkjetPrinter();
        Printer p2 = new LaserPrinter();

        p1.print();
        p2.print();
    }
}
