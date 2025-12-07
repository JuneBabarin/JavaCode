public class Num19
{
    public static void main(String[] args)
    {
        String[] names = {"Alice", "Bob", "Charlie", "Diana"};
        int[] grades = {85, 72, 90, 68};

        System.out.println("Student Grades:");
        for (int i = 0; i < names.length; i++) {
            System.out.println(names[i] + " : " + grades[i]);
        }
    }
}
