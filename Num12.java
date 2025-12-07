public class Num12
{
    public static void main(String[] args)
    {
        int[] numbers = {4, 7, 2, 7, 5, 7, 8};
        int valueToCheck = 7;
        int count = 0;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == valueToCheck) {
                count++;
            }
        }

        if (count >= 3) {
            System.out.println(valueToCheck + " appears at least 3 times.");
        } else {
            System.out.println(valueToCheck + " does not appear at least 3 times.");
        }
    }
}
