import java.util.*;
class MyDQueue//double ended queue;b
{
	int rear,front,max,arr[];
	MyDQueue(int max)
	{
		rear=-1;
		front=-1;
		this.max=max;
		arr=new int[max];
	}
	void enqueuerear(int ele)
	{
		if((front==0 && rear==max-1)||(front==rear+1))
			{
				System.out.println("DQ overflow");
				return;
			}
			if(front==-1)
			{
				front=0;
			}
			if(rear==max-1)
			{
				rear=0;
			}
			else 
			{
				rear=rear+1;
			}
			arr[rear]=ele;
			System.out.println(ele+" data insert");
	}
	void dequeuefront()
	{
		if(front==-1)
		{
			System.out.println("Q underflow");
			return;
		}
		System.out.println("delete element= "+arr[front]);
		if(front==max-1)
		{
			front=0;
			return;
		}
		if(front==rear)
		{
			front=-1;
			rear=-1;
			return;
		}
		arr[front]=0;
		front=front+1;
	}
	void peekfront()
	{
		if(front==-1)
		{
			System.out.println("DQ underflow");
			return;
		}
		System.out.println("top element ="+arr[front]);
	}
	void enqueuefront(int ele)
	{
		if((front==0 && rear==max-1)||(front==rear+1))
			{
				System.out.println("DQ overflow");
				return;
			}
			System.out.println(ele+" data insert");
			if(front==-1)
			{
				front=0;
				rear=0;
			}
			else if(front==0)
			{
				front=max-1;
			}
			else 
			{
				front=front-1;
			}
			arr[front]=ele;
			
	}
	void dequeuerear()
	{
		if(front==-1)
		{
			System.out.println("Q underflow");
			return;
		}
		System.out.println("delete element= "+arr[rear]);
		if(rear==0)
		{
			arr[rear]=0;
			rear=max-1;
			return;
		}
		if(front==rear)
		{
			front=-1;
			rear=-1;
			return;
		}
		rear=rear-1;
	}
	void peekrear()
	{
		if(front==-1)
		{
			System.out.println("CQ underflow");
			return;
		}
		System.out.println("top element ="+arr[rear]);
	}
	void disp()
	{
		if(front==-1)
		{
			System.out.println("CQ underflow");
			return;
		}
		int i;
		if(front<=rear)
		{
			i=front;
			while(i<=rear)
			{
				System.out.println(arr[i]);
				i=i+1;
			}
		}
		else 
		{
			i=front;
			while(i<=max-1)
			{
				System.out.println(arr[i]);
				i=i+1;
			}
			i=0;
			while(i<=rear)
			{
				System.out.println(arr[i]);
				i=i+1;
			}
		}
	}
}
class MyDQueueTest
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("how many element store in Queue");
		MyDQueue m=new MyDQueue(sc.nextInt());
		int ch;
		while(true)
		{
			System.out.println("enter your choice\n1.insert rear\n2.delete front\n3.insert front\n4.delete rear\n5.peek front\n6.peek rear\n7.disp\n8.exit");
			ch=sc.nextInt();
			switch(ch)
			{
			case 1:System.out.println("enter a element to push");
				m.enqueuerear(sc.nextInt());break;
			case 2:m.dequeuefront();break;
			case 3:System.out.println("enter a element to push");
				m.enqueuefront(sc.nextInt());break;
			case 4:m.dequeuerear();break;
			case 5:m.peekfront();break;
			case 6:m.peekrear();break;
			case 7:m.disp();break;
			case 8:System.exit(0);
			default :System.out.println("invalid choice");
			}
		}

	}
}