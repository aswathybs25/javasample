class main{
    public static void main(String args[]){
     Add sum=new Add();
     Div sum1=new Div();
     Multi sum2=new Multi();
    System.out.println(sum.result(10,20));
    System.out.println(sum1.result(40,10));
    System.out.println(sum2.result(2,4));
    }
}


abstract class arithmetricOperation{
 public abstract  int result(int a,int b);//without body

public void sum(){    //body
    System.out.println("this is sum");
}

}
class Add extends arithmetricOperation{
    public int result(int a,int b){
       return a+b;

    }
}
class Div extends arithmetricOperation{
    public int result(int a,int b){
        return a/b;
    }
}
class Multi extends arithmetricOperation{
    public int result(int a,int b){
        return a*b;
    }
}
