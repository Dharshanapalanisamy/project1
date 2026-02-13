import java.util.Scanner;
public class onlineshopping{
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);
        int fprice=sc.nextInt();
        int fdiscount =sc.nextInt();
        int fshipping=sc.nextInt();

        int aPrice = sc.nextInt();
        int aDiscount = sc.nextInt();
        int aShipping = sc.nextInt();

        int sPrice = sc.nextInt();
        int sDiscount = sc.nextInt();
        int sShipping = sc.nextInt();

        int flipkart = fprice - (fprice * fdiscount / 100) + fshipping;
        int snapdeal = sPrice - (sPrice * sDiscount / 100) + sShipping;
        int amazon = aPrice - (aPrice * aDiscount / 100) + aShipping;

        System.out.println("Flipkart Price: " + flipkart);
        System.out.println("Snapdeal Price: " + snapdeal);
        System.out.println("Amazon Price: " + amazon);
         if (flipkart <= snapdeal && flipkart<= amazon) {
            System.out.println("Buy from Flipkart");
        } else if (snapdeal<= amazon) {
            System.out.println("Buy from Snapdeal");
        } else {
            System.out.println("Buy from Amazon");
        }

    }
}