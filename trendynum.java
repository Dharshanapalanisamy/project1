import java.util.Scanner;
public class trendynum{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n<100 || n>999){
            System.out.println("valid");
            return;
        }
        int md=(n/10)%10;
        if(md%3==0){
            System.out.println("Trendy Number");
        } else {
            System.out.println("Not a Trendy Number");

        }
        

    }
}