import java.util.*;

class Node
{
	int data;
	Node next;
}

class Nodedelete
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);

		Node head = null, cur = null, ptr = null;

		char ch = 'y';
		int c=0;

	
		while(ch == 'y')
		{
			c=c+1;
			cur = new Node();

			System.out.println("Enter data"+c+":");
			cur.data = sc.nextInt();

			cur.next = null;

			if(head == null)
			{
				head = cur;	
			}
			else
			{
				ptr.next = cur;
			}
			ptr = cur;

			System.out.println("Add more? y/n");
			ch = sc.next().charAt(0);
		}

		
		ptr = head;

		while(ptr.next.next != null)
		{
			ptr = ptr.next;
		}

		ptr.next = null;

		
		cur = new Node();

		System.out.println("Enter new data:");
		cur.data = sc.nextInt();

		cur.next = null;

		ptr.next = cur;

		
		System.out.println("Final list:");

		ptr = head;

		while(ptr != null)
		{
			System.out.println(ptr.data);
			ptr = ptr.next;
		}
	}
}