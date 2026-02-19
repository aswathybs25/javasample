class main{

    static  void sum(){
        System.out.println("welcome");
    }
    public static void main(String args[]){
       
       sum();
      
    }
}
//function input
class main{
    static void sum(int a,int b){
        System.out.println("your total is "+(a+b));
    }
    public static void main(String args[]){
        sum(10,20);
        sum(10,40);
    }
}
//return keyword
class main{
    static int sum(int a,int b){
        return a+b;
    }
    public static void main(String args[]){
        System.out.println(sum(10,20));
    }
}
//public
class main{
    public int sum(int a,int b){
        return a+b;
    }
    public static void main(String args[]){
        main add =new main();
        System.out.println(add.sum(10,20));
    }
}
import java.util.Scanner;
class main{

    public int sum(int a,int b){
        return a+b;
    }
    public static void main(String args[]){
        Scanner num1= new Scanner(System.in);
        
        main add =new main();
        System.out.println("Enter a number");
        int value1 =num1.nextInt();
        System.out.println("Enter a another number");
        int value2 =num1.nextInt();

        System.out.println(add.sum(value1,value2));
    }


}