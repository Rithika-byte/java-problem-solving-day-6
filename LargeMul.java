
import java.util.Scanner;


public class LargeMul {
    public static int getNumDigit(int x){
        int count=0;
        while(x>0){
            count++;
            x/=10;
        }
        return count;
    }
    public static int karatsuba(int x,int y){
        if(x<10 ||y<10)
            return x*y;
        int m=Math.max(getNumDigit(x),getNumDigit(y));
        int n=m/2;
        int powerOf10=(int)Math.pow(10,n);
        int a=x/powerOf10;
        int b=x%powerOf10;
        int c=y/powerOf10;
        int d=y%powerOf10;
        int ac=karatsuba(a,c);
        int bd=karatsuba(b,d);
        int abcd=karatsuba(a+b, c+d);
        int temp=abcd-bd-ac;
        return ac*(int)Math.pow(10,2*n)+temp*powerOf10+bd;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int y=sc.nextInt();
        int n=karatsuba(x,y);
        System.out.println(n);
    }
    
}
