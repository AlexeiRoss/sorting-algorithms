import java.util.Random;

public class sortingAlgorithmTester
{
    private final static int MAX_VALUE = 100;
    public static void main(String[] args)
    {
        int[] arr = new int[MAX_VALUE];
        Random rand = new Random();

        // assign random values to available arr slots & display assignments in the format of 5 columns
        System.out.printf(" This is the \033[34mUnsorted Data\033[0m\n");
        System.out.println("---------------------------");
        System.out.print("    ");
        for(int i = 0; i < arr.length; i++)
        {
            if ((i%5 == 0) && (i != 0))
            {
                System.out.println();
                System.out.print("    ");
            }
            arr[i] = rand.nextInt(500);
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        SelectionSort.sort(arr); // sort
	    System.out.println();

        // Display Results
        System.out.printf("  This is the \033[35mSorted Data\033[0m\n");
        System.out.println("---------------------------");

        printDetails(arr);

        System.out.println("The array was sorted correctly: " + sortedArrayCheck(arr));
    }

    // Uses brute force to check if array is sorted
    private static boolean sortedArrayCheck(int[] arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            for(int j = i; j < arr.length; j++)
            {
                if (arr[i] > arr[j])
                {
                    return false;
                }
            }
        }
        return true;
    }
    private static void printDetails(int[] arr)
    {
        System.out.print("    ");
        for(int i = 0; i < arr.length; i++)
        {
            if ((i%5 == 0) && (i != 0))
            {
                System.out.println();
                System.out.print("    ");
            }
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}