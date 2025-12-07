import javax.swing.*;

public class Num1
{
    public static void main(String[] args)
    {
        int number;
        
        do {
            number = Integer.parseInt(JOptionPane.showInputDialog("Enter a number between 1 and 100: "));

            if (number < 1 || number > 100) {
                JOptionPane.showMessageDialog(null, "Invalid input! Try Again.");
            }

        } while (number < 1 || number > 100);

        JOptionPane.showMessageDialog(null, "You entered number: " + number);
    }
}