//print number 1 to 50
// class sample{
//     public static void main(String args[]){
//         int i;
//         for(i=1; i<=50; i++){
//             System.out.println(i);
//         }
//     }
// }
// print even number 1 to 100
// class sample{
//     public static void main(String args[]){
//         int i;
//         for(i=2; i<=100;i+=2){
//             System.out.println(i);
//         }
//     }
// }
//print odd number 1 to 50
// class sample{
//     public static void main(String args[]){
//         int i;
//         for(i=1; i<=50; i+=2){
//             System.out.println(i);
//         }
//     }
// }
//multiplication
// class sample {
//     public static void main(String args[]){
//         int num=1;
//         for ( int i=1; i<=10; i++){
//             System.out.println(num+ "x" + i + "=" + (num*i));
//         }
//     }
// }
//sum of natural numbers
// class Sum {
//     public static void main(String[] args) {

//         int sum = 0;

//         for(int i = 1; i <= 10; i++) {
//             sum += i;  
//         }

//         System.out.println("Sum = " + sum);
//     }
// }
//factorial
// class factorial{
//     public static void main(String args[]){
//         int num=5;
//         int fact=1;
//         for (int i=1; i<=num; i++){
//             fact *=i;
//         }
//         System.out.println("factorial =" +fact);
//     }
// }
//reverse
// class ReverseNumber {
//     public static void main(String[] args) {

//         int num = 1234;
//         int reverse = 0;

//         while(num != 0) {
//             int digit = num % 10;
//             reverse = reverse * 10 + digit;
//             num = num / 10;
//         }

//         System.out.println("Reversed Number = " + reverse);
//     }
// }
//pattern
// class pattern{
//     public static void main(String args[]){
//         int i;
//         for(i=1; i<=1; i++){
//             System.out.print(" A ");
//         }
//         System.out.println();
//         for(i=1; i<=2; i++){
//             System.out.print(" B ");
//     }
//        System.out.println();
//         for(i=1; i<=3; i++){
//             System.out.print(" C ");
// }
//         System.out.println();
//        for(i=1; i<=4; i++){
//             System.out.print(" D ");
// }  
//        System.out.println();
//         for(i=1; i<=5; i++){
//             System.out.print(" E ");
//         }
//     }
// }
//STAR PATTERN
// class pattern{
//     public static void main(String args[]){
//         int i;
//         for(i=1; i<=1; i++){
//             System.out.print("*");
//         }
//         System.out.println();
//         for(i=1; i<=2; i++){
//             System.out.print("*");
//     }
//        System.out.println();
//         for(i=1; i<=3; i++){
//             System.out.print("*");
// }
//         System.out.println();
//        for(i=1; i<=4; i++){
//             System.out.print("*");
// }  
//        System.out.println();
//         for(i=1; i<=5; i++){
//             System.out.print("*");
//         }
//     }
// }                    
//array questions
import java.util.Scanner;
class array{
    public static void main(String args[]){
        Scanner ar= new Scanner(System.in);
        int[] arr=new int[5];
        System.out.print("enter the number");

        for(int i=0; i<5; i++){
            arr[i]=ar.nextInt();
            
        }
        System.out.println("you entered");

        for(int i=0; i<5; i++){
            System.out.println(arr[i]);
        }
        ar.close();
    }
}