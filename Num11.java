public class Num11
{
    public static void main(String[] args)
    {
        int[] numbers = {10, 15, 20, 25, 30, 35};

        System.out.print("Even-index elements: ");
        for (int i = 0; i < numbers.length; i += 2) {
            System.out.print(numbers[i] + " ");
        }
    }
}