import java.util.Scanner;
    class Scannerdemo{
       public static void main(String args[]){

        Scanner obj=new Scanner(System.in);
        System.out.println("please enter your name");
        
        String name = obj.nextLine();
        System.out.println("please enter your age");

        int age=obj.nextInt();
        System.out.println("your name is "+ name);

        System.out.println("your age is "+ age);
    }
}
