
class array{
    public static void main(String args[]){
        int [] arr={11,22,33,44,55};
        String [] arr1={"asa","aaa","arf","hdhd"};
        System.out.println(arr[4]);
        System.out.println(arr1[1]);
    }
}
class array{
    public static void main(String args[]){
        int [] arr=new int[5];
        arr[0]=10;
        arr[1]=11;
        arr[2]=12;
        arr[3]=13;
        arr[4]=14;
        System.out.println(arr[0]+arr[2]);
    }
}
  //user array declaration      
        import java.util.Scanner;
       class array{
       public static void main(String args[]){
        int arr[]=new int[5];
        Scanner value= new Scanner(System.in);
        System.out.println("enter a number for 1st position");
        
        arr[0]=value.nextInt();
        System.out.println("enter a number for 2nd postion");
        
        arr[1]=value.nextInt();
        System.out.println("enter a number for 3rd postion");
        
        arr[2]=value.nextInt();
        System.out.println("enter a number for 4th postion");
        
        arr[3]=value.nextInt();
        System.out.println("enter a number for 5th postion");
        arr[4]=value.nextInt();


        System.out.println("your result is" +arr[0]);
    }
}
