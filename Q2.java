
import java.util.Scanner;

public class Q2 {
    public static String rev(String s){
        if(s.length()==0)
            return s;
        return rev(s.substring(1))+s.charAt(0);

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println(rev(s));
    }
}

