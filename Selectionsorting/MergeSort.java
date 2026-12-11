import java.util.Scanner;

class MergeSort
{
    static void merge(int arr[], int low, int mid, int high)
    {
        int i = low;
        int j = mid + 1;
        int k = low;

        int temp[] = new int[arr.length];

        while(i <= mid && j <= high)
        {
            if(arr[i] < arr[j])
            {
                temp[k] = arr[i];
                i++;
            }
            else
            {
                temp[k] = arr[j];
                j++;
            }

            k++;
        }

        while(i <= mid)
        {
            temp[k] = arr[i];
            i++;
            k++;
        }

        while(j <= high)
        {
            temp[k] = arr[j];
            j++;
            k++;
        }

        for(i = low; i <= high; i++)
        {
            arr[i] = temp[i];
        }
    }

    static void mergeSort(int arr[], int low, int high)
    {
        if(low < high)
        {
            int mid = (low + high) / 2;

            mergeSort(arr, low, mid);

            mergeSort(arr, mid + 1, high);

            merge(arr, low, mid, high);
        }
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int arr[] = new int[5];

        System.out.println("Enter 5 elements");

        for(int i = 0; i < 5; i++)
        {
            arr[i] = sc.nextInt();
        }

        mergeSort(arr, 0, 4);

        System.out.println("Sorted array:");

        for(int i = 0; i < 5; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }
}