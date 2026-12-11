import java.util.Scanner;

class InsertionSort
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

        int temp,j;

        for(int i=1;i<5;i++)
        {
            temp=arr[i];
            j=i-1;

            while(j>=0)
            {
                if(arr[j]>temp)
                {
                    arr[j+1]=arr[j];
                    j--;
                }
                else
                {
                    break;
                }
            }

            arr[j+1]=temp;
        }

        System.out.println("Sorted array:");

        for(int i=0;i<5;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
}