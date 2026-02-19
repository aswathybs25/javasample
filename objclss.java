class Main{
    public static void main(String args[]){
       Animal lion=new Animal();
       Animal tiger= new Animal();
        lion.colour="brown";
        lion.age= 15;
        tiger.colour="white";
        tiger.age=12;
        System.out.println(lion.colour);
        System.out.println(lion.age);
        System.out.println(tiger.colour);
        System.out.println(tiger.age);
    }
}

class Animal{
     String colour;
     int age;

}
