public class Num7
{
    public static void main(String[] args)
    {   
        int[] numbers = {-3, 4, -7, 10, -5, 8, -9};

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < 0) {
                numbers[i] = -numbers[i];
            }
        }

        System.out.print("Array has been converted: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
    }
}
