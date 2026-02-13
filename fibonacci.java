import java .util.Scanner;
public class fibonacci{
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int a=0,b=1,c=0;
        if(n==2){
            System.out.print(1);
            return;
        }
        System.out.print(a+" "+b+" ");
        for(int i=3;i<n;i++){
            
            System.out.print(c);
            c = a + b;
            a = b;
            b = c;
        }
    }
}