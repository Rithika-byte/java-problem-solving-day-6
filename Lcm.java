
import java.util.Scanner;
public class Lcm {
    public static int findGcd(int a,int b){
        if(b==0)
            return a;
        return findGcd(b,a%b);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int g=findGcd(a,b);
        int lcm=(a*b)/g;
        System.out.println(lcm);
    }
}
