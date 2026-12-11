import java.util.Scanner;
 
class SelectionSort
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);

        int arr[]=new int[5];

        System.out.println("Enter 5 elements");

        for(int i=0;i<5;i++)
        {
            arr[i]=sc.nextInt(); 
        }

        int min,temp;

        for(int i=0;i<4;i++)
        {
            min=i;

            for(int j=i+1;j<5;j++)
            {
                if(arr[j]<arr[min])
                {
                    min=j;
                }
            }

            temp=arr[i];
            arr[i]=arr[min];
            arr[min]=temp;
        }

        System.out.println("Sorted array:");

        for(int i=0;i<5;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
}