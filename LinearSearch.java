import java.util.Scanner;

class LinearSearch
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int arr[] = new int[5];

        System.out.println("Enter 5 elements:");

        for(int i = 0; i < 5; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter element to search:");

        int search = sc.nextInt();

        int flag = 0;

        for(int i = 0; i < 5; i++)
        {
            if(arr[i] == search)
            {
                System.out.println("Element found at index " + i);
                flag = 1;
                break;
            }
        }

        if(flag == 0)
        {
            System.out.println("Element not found");
        }
    }
}