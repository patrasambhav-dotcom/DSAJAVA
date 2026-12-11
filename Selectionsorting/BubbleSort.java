import java.util.Scanner;

class BubbleSort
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

        int temp;

        for(int i=0;i<4;i++)
        {
            for(int j=0;j<4-i;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }

        System.out.println("Sorted array:");

        for(int i=0;i<5;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
}