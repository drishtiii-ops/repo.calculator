
import java.util.Scanner;
public class calculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter 1st number");
        double input=sc.nextDouble();
        System.out.println("enter 2nd number");
        double input1=sc.nextDouble();
        System.out.println("choose a sign *,/,+,-");
        char op=sc.next().charAt(0);
        double result;
        switch (op)
        {
            case'+':
                result=input1+input;
                System.out.println("answer"+result);
            break;
            case'-':
                result=input1-input;
                System.out.println("answer"+result);
                break;
            case'*':
                result=input1*input;
                System.out.println("answer"+result);
                break;
            case'/':
                result=input/input1;
                System.out.println("answer"+result);

        }


    }
}
