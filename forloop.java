//for loop
class loop{
    public static void main(String args[]){
        int i;
        for(i=0;i<6;i++){
        System.out.println("hi aswathy ur smart");
        }
    }
}
//nested loop
 class loop{
    public static void main(String args[]){
        int i,j;
        for(i=0;i<3;i++){
            for(j=1;j<3;j++){
                System.out.println("welcome to india");
            }
            System.out.println("something else");
        }
    }
 }
//    pattern
class loop{
    public static void main(String args[]){
        int i,j;
        for(i=0;i<=4;i++){
            for(j=0;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
//pyramid
class loop{
    public static void main(String args[]){
        int rows= 6,i,j,k;
       for(i=1; i<=rows; i++){
        for(j=1; j<=rows-i; j++){
            System.out.print(" ");
        }
        for(k=1; k<=i; k++){
            System.out.print(" *");
        }
        System.out.println();
       } 
    }
}