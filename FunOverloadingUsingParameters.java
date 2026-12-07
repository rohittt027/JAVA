
// public class BinomialCoefficient {

//     public static int factorial(int n) {
//         int f = 1;
//         for (int i = 1; i <= n; i++) {
//             f *= i;
//         }
//         return f;
//     }

//     public static int binCoeff(int n, int r) {
//         int factorial_n = factorial(n);
//         int factorial_r = factorial(r);
//         int factorial_nmr = factorial(n - r);

//         return factorial_n / (factorial_r * factorial_nmr);
//     }

//     public static void main(String[] args) {
//         System.out.println(binCoeff(5, 2));
//     }
// }


public class FunOverloadingUsingParameters {
    //fun to calc sum of 2 nums
    public static int sum(int a, int b){
        return a + b;
    }

    //fun to calc sum of 3 nums
    public static int sum(int a, int b, int c){
        return a + b +  c;
    }

public static void main(String[] args) {
    System.out.println(sum(5,3));
    System.out.println(sum(5,3,9));
}

}