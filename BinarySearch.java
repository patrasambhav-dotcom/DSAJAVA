import java.util.Scanner;

class BinarySearch
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int arr[] = new int[5];

        System.out.println("Enter 5 sorted elements:");

        for(int i = 0; i < 5; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter element to search:");

        int search = sc.nextInt();

        int low = 0;
        int high = 4;
        int mid;
        int flag = 0;

        while(low <= high)
        {
            mid = (low + high) / 2;

            if(arr[mid] == search)
            {
                System.out.println("Element found at index " + mid);
                flag = 1;
                break;
            }
            else if(search > arr[mid])
            {
                low = mid + 1;
            }
            else
            {
                high = mid - 1;
            }
        }

        if(flag == 0)
        {
            System.out.println("Element not found");
        }
    }
}