class Node
{
	char data;
	Node right;
	Node left;
}
class Postorderbinarytree
{
	static Node root =null;

	static void preorder(Node ptr)
	{
		if(ptr!=null)
		{
			preorder(ptr.left);

			preorder(ptr.right);

			System.out.println(ptr.data +" ");

			
			
		}

	}
	public static void main(String args[])
	{
		Node a =new Node();
		Node b =new Node();
		Node c =new Node();
		Node d =new Node();
		Node e =new Node();
		Node f =new Node();

		a.data='A';
		b.data='B';
		c.data='C';
		d.data='D';
		e.data='E';
		f.data='F';

		a.left=b;
		a.right=c;
		b.left=d;
		b.right=null;
		c.left=f;
		c.right=e;
		e.left=null;
		e.right=null;
		f.left=null;
		f.right=null;

		root =a;

		System.out.println("Preorder Transversal:");

		preorder(root);
		
	}
}