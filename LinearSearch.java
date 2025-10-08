import java.util.*;

public class LinearSearch{
    public static int linearsearch(int arr[],int key){
   for(int i=0;i<arr.length;i++){
    if(arr[i]==key){
        return i;
    }
    
   }
   return -1;
}

    public static void main(String args[]){
        int arr[]={2,3,5,6,7};
        int key=7;
        int index=linearsearch(arr,key);
        if(index==-1){
            System.out.println("key is not found ");
        }else{
            System.out.println("key is found at:"+index);
        }
    }
}


