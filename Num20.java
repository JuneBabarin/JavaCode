public class Num20
{
    public static void main(String[] args)
    {
        int[] numbers = {10, 22, 35, 40, 18, 50, 7};

        System.out.print("Even numbers greater than 20: ");
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0 && numbers[i] > 20) {
                System.out.print(numbers[i] + " ");
            }
        }
    }
}
