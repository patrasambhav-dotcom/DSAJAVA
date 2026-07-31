import java.util.*;
class Node
{
	int data;
	Node next;

}
class MyQueueL
{
	Node rear,front;
	MyQueueL()
	{
		rear=null;
		front=null;

	}
	void enqueue(int ele)
	{
		Node cur=new Node();
		cur.data=ele;
		if(front==null)
		{
			front =cur;
			rear=cur;
			return;
		}
		rear.next=cur;
		cur.next=null;
		rear=cur;
	}
	void dequeue()
	{
		if(front==null)
		{
			System.out.println("Q underflow");
			return;
		}
		System.out.println("delete element ="+front.data);
		if(front==rear)
		{
			front=null;
			rear=null;
			return;
		}
		front=front.next;
	}
	void peek()
	{
		if(front==null)
		{
			System.out.println("Q underflow");
		}
		System.out.println("top element ="+front.data);
	}
	void disp()
	{
		if(front==null)
		{
			System.out.println("Q underflow");
			return;
		}
		Node ptr=front;
		while(ptr!=null)
		{
			System.out.println(ptr.data);
			ptr=ptr.next;
		}
	}
}
class MyQueueTestL
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		MyQueueL m=new MyQueueL();
		int ch;
		while(true)
		{
			System.out.println("enter your choice\n1.insert\n2.delete\n3.peek\n4.disp\n5.exit");
			ch=sc.nextInt();
			switch(ch)
			{
			case 1:System.out.println("enter element to push");
				m.enqueue(sc.nextInt());break;
			case 2:m.dequeue();break;
			case 3:m.peek();break;
			case 4:m.disp();break;
			case 5:System.exit(0);
			default :System.out.println("invalid choice");
			}
		}
	}
}