import java.util.*;
public class PairsArray{
    public static void pairarray(int numbers[]){
   
     int currSum=0;
     int maxSum=Integer.MIN_VALUE;
      for(int i=0;i<numbers.length;i++){
        currSum=0;
        for(int j=i;j<numbers.length;j++){
        currSum+=numbers[j];

      System.out.println(currSum);
        }
        if(currSum>maxSum){
          maxSum=currSum;
        }
      }
    
   System.out.println("maxsum is :"+maxSum);
    }
  
    public static void main(String args[]){
        int numbers[]={2,4,6,8,10};
pairarray(numbers);

    }
}

