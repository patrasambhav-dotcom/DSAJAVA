import java.util.Scanner;

class QuickSort
{
    static int partition(int arr[],int low,int high)
    {
        int pivot=arr[high];

        int i=low-1;

        for(int j=low;j<high;j++)
        {
            if(arr[j]<pivot)
            {
                i++;

                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }

        int temp=arr[i+1];
        arr[i+1]=arr[high];
        arr[high]=temp;

        return i+1;
    }

    static void quickSort(int arr[],int low,int high)
    {
        if(low<high)
        {
            int p=partition(arr,low,high);

            quickSort(arr,low,p-1);

            quickSort(arr,p+1,high);
        }
    }

    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);

        int arr[]=new int[5];

        System.out.println("Enter 5 elements");

        for(int i=0;i<5;i++)
        {
            arr[i]=sc.nextInt();
        }

        quickSort(arr,0,4);

        System.out.println("Sorted array:");

        for(int i=0;i<5;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
}