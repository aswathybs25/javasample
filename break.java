//break 
class loop{
    public static void main(String args[]){
        int i;
        for(i=0; i<=5; i++){
            System.out.println("i");
            if(i==4){
                System.out.println("i value is 4");
                break;
            }
        }
    }
}
//continue
class loop{
    public static void main(String args[]){
        int i;
        for(i=0; i<=5; i++){
            System.out.println("i");
            if(i==4){
                System.out.println("i value is 4");
                continue;
            }
        }
    }
}