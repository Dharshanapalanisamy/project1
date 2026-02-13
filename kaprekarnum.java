// import java.util.*;

// public class kaprekarnum {

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();

//         if (num < 0) {
//             System.out.println("Invalid input");
//             return;
//         }

//         if (num >= 0 && num <= 9) {
//             System.out.println("Keprekar number");
//             return;
//         }

//         int sq = num * num;
//         int temp = num;
//         int digits = 0;
//         while (temp > 0) {
//             digits++;
//             temp /= 10;
//         }
//         int div = 1;
//         for (int i = 0; i < digits; i++) {
//             div *= 10;
//         }

//         int left = sq / div;
//         int right = sq % div;

//         if (left + right == num) {
//             System.out.println("Keprekar number");
//         } else {
//             System.out.println("Not a Keprekar number");
//         }

//         sc.close();
//     }
// }





import java.util.*;
public class kaprekarnum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		int sq=num*num;
		if(num<0) {
			System.out.println("Invalid input");
		}
		else if(num>=0 && num<=9) {
			System.out.println("The number is "+num);
			
		}
		else if(num>=10&& num<=99) {
			int a=sq/100;
			int b=sq%100;
			System.out.println((a+b)==num?"Keprekar number":"Not a keprekar number");
		}
		else if(num>=100 && num<=999) {
			int a=sq/1000;
			
			int b=sq%1000;
			
			System.out.println((a+b)==num?"Keprekar number":"Not a keprekar number");
		
		}
		else if(num>=1000 && num<=9999) {
			 int a = sq / 10000;
	         int b = sq % 10000;
	         System.out.println((a + b) == num ? "Keprekar number" : "Not a Keprekar number");
			 
		}
		else {
			
	            System.out.println("Number out of supported range");
	        
		}

	}

}