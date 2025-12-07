public class Num2
{
    public static void main (String []args)
    {
        int []nums = {2, 7, 7, 2, 3, 7, 7, 9, 1, 1};
        
        int count = 0;
        for (int x = 0; x < nums.length; x++){
            if (nums[x] == 7){
                count++;
            }
        }
        System.out.println("The number 7 appears " + count + " times.");
    }
}