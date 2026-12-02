public class CallByValue {

    public static void main(String[] args) {
        // Swap - values exchange
        int a = 10;
        int b = 5;

        // Swap
        int temp = a;
        a = b;
        b = temp;

        System.out.println("a = " + a);
        System.out.println("a = " + b);

    }
}