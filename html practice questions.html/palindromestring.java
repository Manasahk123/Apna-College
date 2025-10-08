import java.util.*;
public class palindromestring {
public static boolean isPalindrome(String str){
    int n=str.length();
    for(int i=0;i<str.length()/2;i++){
        if(str.charAt(i)==str.charAt(n-i-1)){
          
         return true;
         
        }
    }
    
    return false;
}
   public static void main(String args[]){
     String str="bob";
    System.out.println( isPalindrome(str));
   } 
}
