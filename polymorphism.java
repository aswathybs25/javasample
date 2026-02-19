//overloading
// class main{
//     public int sum(int a,int b){
//         return a+b;
//      } 
//      public int sum(int a,int b,int c){
//         return a+b+c;
//      }  
//      public int sum(int a,int b ,int c,int d){
//         return a+b+c+d;
//      } 
//     public static void main(String args[]){
//          main add= new main();
//          System.out.println( add.sum(10,20,30,40));
        
     
//     }
// }
//overriding
class main{
    public static void main(String args{}){
       Car obj=new Car();
       obj.enginStart(); 
    }
}
class vehicle{
    public void enginStart(){
        System.out,println("vehicle starting...");
    }
}
    class Car extends vehicle{
        public void enginStart(){
            System.out.println("car starting..");
        }
    }

