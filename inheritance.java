class main{
    public static void main(String args[]){
       car obj=new car();
       obj.name="tata";
       obj.startEngine();
       System.out.println(obj.name);
    }
}

class veichle{
    String name;
    public void startEngine(){
        System.out.println("starting engine");
    }
}
class car extends veichle{


}