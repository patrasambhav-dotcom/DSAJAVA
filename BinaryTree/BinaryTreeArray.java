import java.util.Scanner;

class BinaryTreeArray
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int tree[] = new int[5];

        
        System.out.println("Enter 5 nodes of the binary tree:");
        for(int i = 0; i < tree.length; i++)
        {
            tree[i] = sc.nextInt();
        }

       
        System.out.println("Array Representation of Binary Tree:");
        for(int i = 0; i < tree.length; i++)
        {
            System.out.println("Index " + i + " : " + tree[i]);
        }

        
        System.out.println("Binary Tree Structure:");
        System.out.println(" Root" + tree[0]);
        System.out.println(" Left Child of root"+tree[1]);
        System.out.println(" Right child of root" + tree[2]);
        System.out.println(" Left child of "+tree[1]+":"+tree[3]);
        System.out.println("Right child of " + tree[1] + ":" + tree[4]);

        sc.close();
    }
}