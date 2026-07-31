import java.util.*;
class MyStack
{
	int max=100;
	char[] L;
	int top;

	MyStack()
	{
		L= new char[max];
		top=-1;
	}
	void push(char ele)
	{
		if(top == max-1)
		{
			System.out.println("Overflow !");
			return;
		}
		top=top+1;
		L[top]=ele;
	}
	char pop()
	{
		if(top==-1)
		{
			System.out.println("Underflow");
			return'\0';
		}
		char ele=L[top];
		top=top-1;
		return ele;
	}
	char peek()
	{
		if(top ==-1)return '\0';
		return L[top];
	}
	boolean isEmpty()
	{
		return top==-1;
	}
}
class InfixToPrefix
{
	boolean operand(char ch)
	{
		return(ch>='a'&&ch<='z')||(ch>='A'&& ch<='Z')||(ch>='0'&&ch<='9');
	}
	boolean operator(char ch)
	{
		return ch =='+'||ch =='-'||ch =='*'||ch =='/'||ch =='^';
	}
	int precedence(char ch)
	{
		if(ch == '^') return 3;
		else if(ch == '*'|| ch == '/') return 2;
		else if( ch == '+'|| ch == '-')return 1;
		else return 0;
	} 
	String intopost(String s,MyStack L)
	{
		String p="";
		s=s+')';
		L.push('(');
		for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (operand(ch)) {
                p = p + ch;
            }
            else if (ch == '(') {
                L.push(ch);
            }
            else if (operator(ch)) {
                char x = L.pop();
                while (operator(x) && precedence(x) >= precedence(ch)) {
                    p = p + x;
                    x = L.pop();
                }
                L.push(x);
                L.push(ch);
            }
            else if (ch == ')') {
                char x = L.pop();
                while (x!= '(') {
                    p = p + x;
                    x = L.pop();
                }
            }
        }
        return p;
	}
	String intopre(String s)
	{
		String rev="";
		int i;
		for(i=s.length()-1;i>=0;i--)
		{
			rev = rev+ s.charAt(i);
		}

		String temp="";
		for(i=0;i<rev.length();i++)
		{
			char ch=rev.charAt(i);
			if(ch =='(')
			{
				temp = temp+')';
			}
			else if(ch == ')')
			{
				temp =temp+'(';
			}
			else 
			{
				temp =temp+ch;
			}
		}
		MyStack sm= new MyStack();
		String post= intopost(temp,sm);

		String pre ="";
		for(int q=post.length()-1;q>=0;q--)
		{
			pre =pre + post.charAt(q);
		}
		return pre;
	}
}
class Test2
{
	public static void main(String args[])
	{ 
		Scanner sc=new Scanner(System.in);
		MyStack s=new MyStack();
		InfixToPrefix ob=new InfixToPrefix();

		System.out.println("enter an infix expression :");
		String i=sc.nextLine();
		String p=ob.intopre(i);
		System.out.println("Prefix expression = " + p);

        sc.close();
	}
}