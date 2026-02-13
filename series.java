import java.util.Scanner;
public class series {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();  
        for(int i = 1; i <= n; i++) {
            if(i%2==0){
            int num = i*i-2; 
            System.out.print(num + " ");
        
        }else{
            int num = i*i-1;
            System.out.print(num + " ");
            }

        }
    }
}
      