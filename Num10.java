public class Num10
{
    public static void main(String[] args)
    {
        int[] numbers = {3, 7, 9, 4, 5, 8};
        int index = -1;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.println("The first even number is at index: " + index);
        } else {
            System.out.println("No even number found in the array.");
        }
    }
}
