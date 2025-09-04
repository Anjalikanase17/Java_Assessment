import java.util.Scanner;
public class ReverseNo{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
        
        int reverseNo = 0;
        while (num != 0) {
            int digit = num % 10;
            reverseNo = reverseNo * 10 + digit;
            num /= 10;
        }

        System.out.println("Reversed Number: " + reverseNo);
        sc.close();
    }
}