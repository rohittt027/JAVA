public class ProductOfA_B_By_Fun_Method {

    public static int Multiply(int a, int b) {
        
        int prod = a * b;
        return prod;
    }

    public static void main(String[] args) {

    int a = 3;
    int b = 5;
    int prod = Multiply(a, b);
    System.out.println("a * b =" + prod);
    prod = Multiply(10, 20);
    System.out.println("a * b =" + prod);

    

    }
}