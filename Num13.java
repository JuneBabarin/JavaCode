public class Num13
{
    public static void main(String[] args)
    {
        int[] grades = {80, 60, 90, 70, 85, 50, 75};
        int passed = 0;
        int failed = 0;

        for (int i = 0; i < grades.length; i++) {
            if (grades[i] >= 75) {
                passed++;
            } else {
                failed++;
            }
        }

        System.out.println("Number of students who passed: " + passed);
        System.out.println("Number of students who failed: " + failed);
    }
}
