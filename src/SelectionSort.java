public class SelectionSort
{
    public static void sort(int[] arr)
    {
        for (int i = 0; i < arr.length; i++) 
        {
            int minimumValueIndex = i;
            for (int j = i; j < arr.length; j++) 
            {
                if (arr[minimumValueIndex] > arr[j])
                {
                    minimumValueIndex = j;
                }
            }
            swapInt(arr,minimumValueIndex,i);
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