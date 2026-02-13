import java.util.Scanner;
public class hotelrooms{
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);
        int month=sc.nextInt();
        int roomrent=sc.nextInt();
        int days=sc.nextInt();
        if (month < 1 || month > 12) {
            System.out.print("Invalid Input");
            return;
        }
        if (month == 4 || month == 5 || month == 6 ||month == 11 || month == 12)
            {
            roomrent = roomrent + (roomrent * 20/100);
            }
            int tariff= roomrent * days;
            System.out.print(tariff);
    }
}