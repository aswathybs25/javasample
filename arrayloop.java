//array loop
class array{
    public static void main(String args[]){
        int arr[]={10,20,30,40,50};
        
        for(int i=0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}
//minimum value
class array{
    public static void main(String args[]){
        int arr[]={10,20,30,40,50};
         int min=arr[0];
        for(int i=0; i<arr.length; i++){
            if(arr[i]<min){
              min=arr[i];
            }
        }
        System.out.println("smallest value is " +min);
    }
}

//minimum value
class array{
    public static void main(String args[]){
        int arr[]={10,20,30,40,50};
         int max=arr[0];
        for(int i=0; i<arr.length; i++){
            if(arr[i]>max){
              max=arr[i];
            }
        }
        System.out.println("largest value is " +max);
    }
}

//duplicate operation
class array{
    public static void main(String args[]){

        int arr[]={1,2,3,4,2,7,8,8,3};
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i]==arr[j]){
                    System.out.println(arr[j]);
                }
            }
        }
    }
}