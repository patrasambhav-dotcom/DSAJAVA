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
class PrefixToPostfix
{
	boolean operand(char ch)
	{
		return(ch>='a'&&ch<='z')||(ch>='A'&& ch<='Z')||(ch>='0'&&ch<='9');
	}
	boolean operator(char ch)
	{
		return ch =='+'||ch =='-'||ch =='*'||ch =='/'||ch =='^';
	}
	
	
	String pretopost(String s)
	{
		MyStack st=new MyStack();

		for(int i =s.length()-1;i>=0;i--)
		{
			char ch=s.charAt(i);

			if(operand(ch))
			{
				st.push("" +ch);
			}
			else if(operator(ch))
			{
				String op1=st.pop();
				String op2=st.pop();

				String temp =op1+op2+ch;

				st.push(temp);
			}
		}
		return st.pop();
	}
	
}
class Test6
{
	public static void main(String args[])
	{ 
		Scanner sc=new Scanner(System.in);
		
		PrefixToPostfix ob=new PrefixToPostfix();

		System.out.println("enter an Prefix expression :");
		String pre=sc.nextLine();
		String post=ob.pretopost(pre);
		System.out.println("Postfix expression = " + post);

        sc.close();
	}
}