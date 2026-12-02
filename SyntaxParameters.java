// import java.util.Scanner;

// public class SyntaxParameters {
//     public static void printHelloWorld(){
//         System.out.println("Hello World");
//         System.out.println("Hello World");
//         System.out.println("Hello World");
//     }

//     public static int CalculateSum(){ //prameters or formal parameters
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int sum = a + b;
//         System.out.println("sum is : "+ sum);
//         return sum;
//     }
//     public static void main(String[] args) {
//         printHelloWorld();
//         CalculateSum(); //arguments or actual parameters

//     }

// }

// --------------------------------------------------------------------------------------------------------

// import java.util.Scanner;

// public class SyntaxParameters {
//     public static void CalculateSum(int a, int b) { //prameters or formal parameters
//         int sum = a + b;
//         System.out.println("sum is :" + sum);
//     }

//     public static void main(String[] args) { 
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter a value :");
//         int a = sc.nextInt();
//         System.out.print("enter b value :");
//         int b = sc.nextInt();
//         CalculateSum(a, b); //arguments or actual parameters
//         sc.close();

//     }
// }