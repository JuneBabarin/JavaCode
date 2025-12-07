public class Num5
{
    public static void main(String[] args)
    {
        int[] numbers = {3, 5, 9, 7, 2, 8};

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == 7) {
                System.out.println("Found 7 at index " + i);
                break;
            }
        }
        
        System.out.println("Loop has ended.");
    }
}