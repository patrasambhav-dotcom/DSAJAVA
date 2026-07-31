class Node 
{
	int data;
	Node left,right;

	Node(int data)
	{
		this.data=data;
	}
}
class Queue
{
	Node arr[]=new Node[20];
	int front=0;
	int rear=-1;

	void enqueue(Node x)
	{
		arr[++rear]=x;
	}
	Node dequeue()
	{
		return arr[front++];
	}
	boolean isEmpty()
	{
		return front>rear;
	}
}
public class QueueBinary
{
	static void levelOrder(Node root)
	{
		if(root ==null)
		{
			return;
		}
		Queue q=new Queue();
		q.enqueue(root);

		while(!q.isEmpty())
		{
			Node temp=q.dequeue();
			System.out.println(temp.data + " ");

			if(temp.left != null)
			{
				q.enqueue(temp.left);
			}
			if(temp.right !=null)
				{
					q.enqueue(temp.right);
				}
		}
	}

	 public static void main(String args[])
	 {
	 	Node n10=new Node(10);
	 	Node n20=new Node(20);
	 	Node n30=new Node(30);
	 	Node n40=new Node(40);
	 	Node n50=new Node(50);
	 	Node n60=new Node(60);


	 	n10.left=n20;
	 	n10.right=n30;
	 	n20.right=n40;
	 	n40.left=n50;
	 	n30.right=n60;

	 	System.out.println("level order :");
	 	levelOrder(n10);
	 }

}