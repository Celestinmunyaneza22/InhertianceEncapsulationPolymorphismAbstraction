class MathUtils {
    static int square(int x) {
        return x * x;
    }
}
public class staticvarmeth {
    public static void main(String[] args) {
        int result = MathUtils.square(5); // No need to create an object
        System.out.println("Square of 5: " + result);
    }
}
