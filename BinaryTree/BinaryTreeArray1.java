 class BinaryTreeArray1
{
    public static void main(String[] args)
    {
        
        char tree[] = {'A', 'B', 'C', 'D', 'E'};

        
        for (int i = 0; i < tree.length; i++)
        {
            System.out.print("Node: " + tree[i]);

            int left = 2 * i + 1;
            int right = 2 * i + 2;

            if (left < tree.length)
                System.out.print("  Left: " + tree[left]);

            if (right < tree.length)
                System.out.print("  Right: " + tree[right]);

            System.out.println();
        }
    }
}