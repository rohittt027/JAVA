// public class BinomialCoefficient {

//     public static int factorial(int n) {
//         int f = 1;

//         for (int i = 1; i <= n; i++) {
//             f = i * f;
//         }

//         return f;
//     }

//     public static int binCoeff(int n, int r) {

//         int n_fact = factorial(n);
//         int r_fact = factorial(r);
//         int nmr_fact = factorial(n - r);

//         int binCoeff = n_fact / (r_fact * nmr_fact);

//         return binCoeff;
//     }

//     public static void main(String[] args) {
//         System.out.println(binCoeff(5, 2));
//     }
// }

// --------------------------------------------------------------------------------------------------------

public class BinomialCoefficient {

    public static int factorial(int n) {
        int f = 1;
        for (int i = 1; i <= n; i++) {
            f *= i;
        }
        return f;
    }

    public static int binCoeff(int n, int r) {
        int factorial_n = factorial(n);
        int factorial_r = factorial(r);
        int factorial_nmr = factorial(n - r);

        return factorial_n / (factorial_r * factorial_nmr);
    }

    public static void main(String[] args) {
        System.out.println(binCoeff(5, 2));
    }
}