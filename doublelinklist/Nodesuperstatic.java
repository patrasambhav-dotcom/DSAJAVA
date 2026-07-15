import java.util.*;
class Node 
{
	int data;
	Node next;
	Node prev;
}
class Nodetest
{
	static Node head;
	static void create()
	{
		Scanner sc=new Scanner(System.in);
		Node cur=null,ptr=null,prev=null;
		char ch='y';
		int c=0;
		while(ch=='y')
		{
			c=c+1;  
			cur=new Node();
			System.out.println("enter node "+c+" data");
			cur.prev=null;
			cur.data=sc.nextInt();
			cur.next=null;
			if(head==null)
			{
				head=cur;
			}
			else 
			{
				ptr.next=cur;
				cur.prev=ptr;
			}
			ptr=cur;
			System.out.println("Do you want to create next enter 'y' otherwise eneter 'n'");
			ch=sc.next().charAt(0);
		}
	}
	static void dispFor()
		{
			System.out.println("elements in forward");
			Node ptr=head;
			while(ptr!=null)
			{
				System.out.println(ptr.data);
				ptr=ptr.next;
			}

		}
    static void DispBack()
    {
    	System.out.println("elements in backward direction");
    	Node ptr=head;
    	while(ptr.next!=null)  
    	{
    		ptr=ptr.next;
    	}
    	while(ptr!=null)
    	{
    		System.out.println(ptr.data);
    		ptr=ptr.prev;

    	}

    }
}
class Nodesuperstatic 
{
	public static void main(String arg[])
	{
		Nodetest.create();
		Nodetest.dispFor();
		Nodetest.DispBack();
	}
}