class main{
    public static void main(String args[]){
      Book obj =new Book();
      System.out.println(obj.getPage());
      obj.setPage(20);
    }
}
class Book{
    private  int page1= 1;
     String page2="Hi everyone";
     public int getPage(){
       return page1;      
       }                                  //get a method
       public void  setPage(int a){
        page1= a;
       }
}


