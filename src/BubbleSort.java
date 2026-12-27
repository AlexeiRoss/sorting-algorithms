public class BubbleSort 
{
    // Bubbles up one number to their correct location once a loop. The Loop runs n^2 times to ensure each number has bubbled to the correct location.
    public static void sort(int[] arr)
    {
        boolean sorted;
        for(int i = 0; i < arr.length-1;i++)
        {
            sorted = true;
            for(int j = 0; j < arr.length-1; j++)
            {
                if (arr[j]>arr[j+1])
                {
                    swapInt(arr,j,j+1);
                    sorted = false;
                }
            }
            if (sorted) 
            {
                break;
            }
        }
    }

    // Helper Method
    private static void swapInt(int[] arr, int leftIndex, int rightIndex)
    {
        int temp = arr[leftIndex];
        arr[leftIndex] = arr[rightIndex];
        arr[rightIndex] = temp;
    }
}