class MathOps {
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }
}
public class complitime {
    public static void main(String[] args) {
        MathOps m = new MathOps();
        System.out.println(m.add(5, 10));        // int version
        System.out.println(m.add(5.5, 4.5));     // double version
    }
}
