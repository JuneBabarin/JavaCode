import java.util.*;

public class Num9
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        int sum = 0;
        int number;

        do {
            System.out.print("Enter a number (0 to stop): ");
            number = input.nextInt();
            sum += number;
        } while (number != 0);

        System.out.println("The sum of all numbers is: " + sum);
    }
}
