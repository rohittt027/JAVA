public class FunOverloadingUsingDataTypes {

//     //fun to calc sum of 2 nums
//     public static int sum(int a, int b){
//         return a + b;
//     }

//     //fun to calc sum of 3 nums
//     public static int sum(int a, int b, int c){
//         return a + b +  c;
//     }

// public static void main(String[] args) {
//     System.out.println(sum(5,3));
//     System.out.println(sum(5,3,9));
// }

// --------------------------------------------------------------------------------------------------------

//fun to cal int sum
public static int sum(int a, int b){
    return a + b;
}

//fun to cal float sum
public static float sum(float a, float b){
    return a + b;
}

public static void main(String[] args) {
    System.out.println(sum(9, 7));
    System.out.println(sum(5.5f, 7.5f));
}
}