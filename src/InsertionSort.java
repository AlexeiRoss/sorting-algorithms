public class InsertionSort
{
    public static void sort(int[] arr)
    {
        for (int i = 1; i < arr.length; i++)
        {
            if (arr[i-1] > arr[i])
            {
                int temp = arr[i];
                int j = i;
                while ((j > 0) && (arr[j-1] > temp))
                {
                    arr[j] = arr[--j]; //shift right & iterate
                }
                arr[j] = temp;
            }
        }
    }
}