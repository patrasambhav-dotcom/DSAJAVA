import java.util.*;
class Node 
{
	int data;
	Node next;
}
class MyStackl
{
	static Node top;
	MyStackl()
	{
		top=null;
	}
	void push(int ele)
	{
		Node cur=new Node();
		cur.data=ele;
		cur.next=top;
		top=cur;
		System.out.println(ele+"data insert");
	}
	void pop()
	{
		if(top==null)
		{
			System.out.println("stack underflow");
			return;
		}
		System.out.println("delete element"+top.data);
		top=top.next;
	}
	void peek()
	{
		if(top==null)
		{
			System.out.println("stack underflow");
			return;
		}
		System.out.println("top element"+top.data);

	}
	void disp()
	{
		if(top==null)
		{
			System.out.println("stack underflow");
			return;

		}
		Node ptr=top;
		while(ptr!=null)
		{
			System.out.println(ptr.data);
			ptr=ptr.next;
			
		}
	}
}
class MyStackTestl
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		MyStackl m=new MyStackl();
		int ch;
		while(true)
		{
			System.out.println("enter your choice\n1.push\n2.pop\n3.peek\n4.disp\n5.exit");
			ch=sc.nextInt();
			switch(ch)
			{
			case 1:System.out.println("enter a element to push");
				m.push(sc.nextInt());break;
			case 2:m.pop();break;
			case 3:m.peek();break;
			case 4:m.disp();break;
			case 5:System.exit(0);
			default :System.out.println("invalid choice");
			}
		}
	}
}