public class Num17
{
    public static void main(String[] args)
    {
        int[] numbers = {10, 25, 30, 15, 20};
        int highest = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > highest) {
                secondHighest = highest;
                highest = numbers[i];
            } else if (numbers[i] > secondHighest && numbers[i] != highest) {
                secondHighest = numbers[i];
            }
        }

        if (secondHighest != Integer.MIN_VALUE) {
            System.out.println("The second highest number is: " + secondHighest);
        } else {
            System.out.println("There is no second highest number in the array.");
        }
    }
}