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
		F.prev=T;
		F.data=10;
		F.next=S;
		S.prev=F;
		S.data=20;
		S.next=T;
		T.prev=S;
		T.data=30;
		T.next=F;
		System.out.println("forward ");
		Node ptr=F;
		do
		{
			System.out.println(ptr.data);
			ptr=ptr.next;
		}while(ptr!=F);
	System.out.println("backward ");
		ptr=F.prev;
		do
		{
			System.out.println(ptr.data);
			ptr=ptr.prev;
		}while(ptr!=F.prev);

	}
}