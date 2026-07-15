class Node
{
	Node prev;
	int data;
	Node next;
}
class Node3
{
	public static void main(String args[])
	{
		Node F=new Node();
		Node S=new Node();
		Node T=new Node();
		F.prev=null;
		F.data=10;
		F.next=S;
		S.prev=F;
		S.data=20;
		S.next=T;
		T.prev=S;
		T.data=30;
		T.next=null;

		Node ptr=F,temp=null;
		System.out.println("forward display");
		while(ptr!=null)
		{
			System.out.println(ptr.data);
			temp=ptr;
			ptr=ptr.next;
		}
		System.out.println("backward display");
		while(temp!=null)
		{
			System.out.println(temp.data);
			temp=temp.prev;
		}


	}
}