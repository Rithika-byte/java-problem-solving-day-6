
import java.util.*;

public class Leetcode2344 {
    public static int findGcd(int a,int b){
        if(b==0)
            return a;
        return findGcd(b, a%b);
    }
    public static int minOperations(int[] nums,int[] numsDivide){
        Arrays.sort(nums);
        int g=numsDivide[0];
        for(int i=1;i<numsDivide.length;i++){
            g=findGcd(g,numsDivide[i]);
        }
        for(int i=0;i<nums.length;i++){
            if(g%nums[i]==0){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();
        int nums[]=new int[n1];
        for(int i=0;i<n1;i++){
            nums[i]=sc.nextInt();
        }
        int n2=sc.nextInt();
        int numsDivide[]=new int[n2];
        for(int i=0;i<n2;i++){
            numsDivide[i]=sc.nextInt();
        }
       int n= minOperations(nums,numsDivide);
       System.out.println(n);
    }
    
}
