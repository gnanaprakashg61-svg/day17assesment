import java.util.Arrays;

class QuickSort {

    // Quick sort function
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {

            // Find partition index
            int pi = partition(arr, low, high);

            // Sort left side
            quickSort(arr, low, pi - 1);

            // Sort right side
            quickSort(arr, pi + 1, high);
        }
    }

    // Partition function
    public static int partition(int[] arr, int low, int high) {

        int pivot = arr[high]; // Taking last element as pivot
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (arr[j] < pivot) {
                i++;

                // Swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Place pivot at correct position
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    public static void main(String[] args) {

        int[] arr = {10, 7, 8, 9, 1, 5};

        quickSort(arr, 0, arr.length - 1);

        System.out.println(Arrays.toString(arr));
    }
}
