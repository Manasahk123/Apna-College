import java.util.*;
public class Seaerchsortedmatrix {
    public static boolean searchsortedmatrix(int matrix[][],int key){
     int row=0;int col=matrix[0].length-1;

     while(row<matrix.length&&col>=0){
      if(matrix[row][col]==key){
    System.out.println("key is found"+" ("+row+","+ col+")");
    return true;
      }else if(matrix[row][col]<key){
        row++;
      }else{
        col--;
      }
     }
     
     System.out.print("key not found");
     return false;
    } 
    public static void main(String args[]){
        int matrix[][]={{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        int key = 2;
        searchsortedmatrix(matrix,key);
    }
}
