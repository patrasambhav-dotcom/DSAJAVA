import java.util.*;
class Myqueue
{
	int rear,front,max,arr[];
	Myqueue(int max)
	{
		rear=-1;
		front =-1;
		this.max=max;
		arr=new int[max];

	}
	void enqueue(int ele)
	{
		if(rear==max-1)
		{
			System.out.println("Q overflow");
			return;
		}
		if(front==-1)
		{
			front = 0;
		}
		rear=rear+1;
		arr[rear]=ele;
		System.out.println(ele+"data insert");

	}
	void dequeue()
	{
		if(front==-1)
		{
			System.out.println("Q underflow");
			return;
		}
		System.out.println("delete element ="+arr[front]);
		if(front==rear)
		{
			front=-1;
			rear=-1;
			return;
		}
		arr[front]=0;
		front=front-1;

	}
	void peek()
	{
		if(front==-1)
		{
			System.out.println("Q underflow");
			return;
		}
		System.out.println("Top element ="+arr[front]);
		
	}
	void disp()
	{
		if(front==-1)
		{
			System.out.println("Q underflow");
			return;
		}
		int i=front;
		while(i<=rear)
			{
				System.out.println(arr[i]);
				i=i+1;
			}

	}
}
class MyQueueTest
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("how many element store in Queue");
		Myqueue m=new Myqueue(sc.nextInt());
		int ch;
		while(true)
		{
			System.out.println("enter your choice\n1.insert\n2.delete\n3.peek\n4.disp\n5.exit");
			ch=sc.nextInt();
			switch(ch)
			{
			case 1:System.out.println("enter a element to push");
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