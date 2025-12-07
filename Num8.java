public class Num8
{
    public static void main(String[] args)
    {
        int[] A = {3, 5, 7, 9, 11};
        int[] B = new int[A.length];

        for (int i = 0; i < A.length; i++) {
            B[i] = A[i];
        }

        System.out.print("Array B: ");
        for (int i = 0; i < B.length; i++) {
            System.out.print(B[i] + " ");
        }
    }
}