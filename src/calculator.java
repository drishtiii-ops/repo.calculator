
import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int myNumber = (int)(Math.random() * 100);

        int userNumber;

        do {
            System.out.println("Guess my number:");
            userNumber = sc.nextInt();

            if (userNumber == myNumber) {
                System.out.println("WOOHOO... CORRECT NUMBER!!!");
                break;
            }
            else if (userNumber > myNumber) {
                System.out.println("Your number is  large");
            }
            else {
                System.out.println("Your number is  small");
            }

        } while (userNumber >= 0);

    }
}
