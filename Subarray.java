import java.util.*;
public class Subarray {
    public static void subarray(int numbers[]) {
      int ms=Integer.MIN_VALUE;
      int cs=0;
       for(int i=0;i<numbers.length;i++){
        int start=i;
        cs=0;
        for(int j=i;j<numbers.length;j++){
          cs+=numbers[j];
          }
          if(ms<cs){
            ms=cs;
          }
         
        }
      
       System.out.println("max sum is : "+ms);
    }

    public static void main(String args[]) {
        int numbers[] = { 2, 4, 6, 8, 10 };
        subarray(numbers);
    }
}
