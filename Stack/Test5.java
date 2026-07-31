import java.util.*;
class MyStack
{
	int max=100;
	String L[];
	int top;

	MyStack()
	{
		L= new String[max];
		top=-1;
	}
	void push(String ele)
	{
		if(top == max-1)
		{
			System.out.println("Overflow !");
			return;
		}
		top=top+1;
		L[top]=ele;
	}
	String pop()
	{
		if(top==-1)
		{
			System.out.println("Underflow");
			return"";
		}
		String ele=L[top];
		top=top-1;
		return ele;
	}
	
}
class PostfixToPrefix
{
	boolean operand(char ch)
	{
		return(ch>='a'&&ch<='z')||(ch>='A'&& ch<='Z')||(ch>='0'&&ch<='9');
	}
	boolean operator(char ch)
	{
		return ch =='+'||ch =='-'||ch =='*'||ch =='/'||ch =='^';
	}
	
	
	String posttopre(String s)
	{
		MyStack st=new MyStack();

		for(int i =0;i<s.length();i++)
		{
			char ch=s.charAt(i);

			if(operand(ch))
			{
				st.push("" +ch);
			}
			else if(operator(ch))
			{
				String op2=st.pop();
				String op1=st.pop();

				String temp =ch+op1+op2;

				st.push(temp);
			}
		}
		return st.pop();
	}
	
}
class Test5
{
	public static void main(String args[])
	{ 
		Scanner sc=new Scanner(System.in);
		
		PostfixToPrefix ob=new PostfixToPrefix();

		System.out.println("enter an postfix expression :");
		String post=sc.nextLine();
		String pre=ob.posttopre(post);
		System.out.println("Prefix expression = " + pre);

        sc.close();
	}
}