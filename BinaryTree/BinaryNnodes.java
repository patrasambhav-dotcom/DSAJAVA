import java.util.*;
class Node
{
	char data;
	Node left,right;

	Node(char data)
	{
		this.data=data;
		left=null;
		right=null;
	}
}
public class BinaryNnodes
{
	static Scanner sc=new Scanner(System.in);

	static Node createTree(char data)
	{
		Node root =new Node(data);

		System.out.print("Enter left child of "+data+" (- for null):");
		char left=sc.next().charAt(0);

		if(left != '-')
		{
			root.left=createTree(left);

		}
		System.out.print("enter right child of "+data+" (- for null):");
		char right=sc.next().charAt(0);

		if(right!='-')
		{
			root.right=createTree(right);
		}
		return root;

	}
	static void disp(Node root)
	{
		if(root ==null)
		{
			return;
		}
		System.out.print("Node : "+root.data);
		if(root.left!=null)
		{
			System.out.print("Left :"+root.left.data);
		}
		if(root.right!=null)
		{
			System.out.print("Right :"+root.right.data);
		}
		System.out.println();

		disp(root.left);
		disp(root.right);
    }
		 public static void main(String[] args)
		 {
        System.out.print("Enter root node: ");
        char rootData = sc.next().charAt(0);

        Node root = createTree(rootData);

        System.out.println("\nBinary Tree:");
        disp(root);

	    }
}