package mergsort;
import java.util.Scanner;

public class MergSort {
    int aux[]; // helper array

    // Divide the array into two subarrays, sort them, and merge them
    void mergesort(int arr[], int low, int high) {
        if (low < high) {
            // Find the middle point
            int mid = low + (high - low) / 2;

            // Sort both halves
            mergesort(arr, low, mid);
            mergesort(arr, mid + 1, high);

            // Merge sorted halves
            merge(arr, low, mid, high);
        }
    }

    // Merge two sorted subarrays arr[low..mid] and arr[mid+1..high]
    void merge(int arr[], int low, int mid, int high) {
        int i = low, j = mid + 1;

        // Copy data to aux[]
        for (int k = low; k <= high; k++) {
            aux[k] = arr[k];
        }

        // Merge back to arr[]
        for (int k = low; k <= high; k++) {
            if (i > mid) {
                arr[k] = aux[j++];
            } else if (j > high) {
                arr[k] = aux[i++];
            } else if (aux[j] < aux[i]) {
                arr[k] = aux[j++];
            } else {
                arr[k] = aux[i++];
            }
        }
    }

    // Driver program
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter " + n + " elements (separated by spaces):");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        MergSort ms = new MergSort();
        ms.aux = new int[n];  // initialize auxiliary array
        ms.mergesort(arr, 0, n - 1);

        System.out.println("\nSorted array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        sc.close();
    }
}
