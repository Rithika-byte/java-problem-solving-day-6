
import java.util.Scanner;

public class SubSequence {
    public static void subSequence(String s,int index,String temp){
        if(index==s.length()){
            System.out.print(temp+" ");
            return;
        }
        subSequence(s, index+1, temp+s.charAt(index));
        subSequence(s, index+1, temp);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        subSequence(s,0,"");
    }
}
