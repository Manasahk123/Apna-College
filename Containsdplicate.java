import java.util.*;
public class Containsdplicate {

    public static boolean contains(int nums[]){
int n=nums.length;
//         for(int i=0;i<n;i++){
//             for(int j=i+1;j<n;j++){
// if(nums[i]==nums[j]){
//     return true;
// }
//             }
//         }
//         return false;
HashSet<Integer> hs=new HashSet<>();
for(int i=0;i<n;i++){
    if(hs.contains(nums[i])){
        return true;
    }
    else{
        hs.add(nums[i]);
    }
}
return false;
    }
    public static void main(String[] args) {
    
        int nums[]={3,4,2,7,8};
       System.out.println(contains(nums));
    }
}
