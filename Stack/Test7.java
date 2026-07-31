import java.util.*;
class Stack
{
	int top;
	int arr[];
	int cap;
	Stack()
	{
		top=-1;
		cap=20;
		arr=new int[cap];
	}
	void push(int ele)
	{
		top++;
		arr[top]=ele;
	}
	int pop()
	{
		int item=arr[top];
		arr[top]=0;
		top=top-1;
		return item;
	}
}
class Pre_Evaluate
{
	Stack st=new Stack();
	int preEval(String prefix)
	{
		int i;
		int item1,item2,r=0;
		for(i=prefix.length()-1;i>=0;i--)
		{
			char ch;
			ch=prefix.charAt(i);
			if(ch==' ')
			{
				continue;
			}
			if(isOperand(ch))
			{
				if(ch>='0'&& ch<='9')
				{
					int su=0;
					int place=1;
					
					while(isOperand(ch))
					{
						if(ch>='0'&& ch<='9')
						{
							su=(ch - '0')*place+su;
							
						}
						i--;
						if(i>=0)
						{
							ch=prefix.charAt(i);
						}
						else 
						{
							break;
						}
						ch=prefix.charAt(i);
						
					}
					i++;
					st.push(su);

				}
				else 
				{
					Scanner sc=new Scanner(System.in);
					System.out.println("enter the value of "+ch);
                    r=sc.nextInt();
                    st.push(r);
				}
			}
			if(isOperator(ch))
			{
				item1=st.pop();
				item2=st.pop();
				if(ch=='+')
				{
					st.push(item1+item2);
				}
				else if(ch=='-')
				{
					st.push(item1-item2);
				}
				else if(ch=='*')
				{
					st.push(item1*item2);
				}
				else if(ch=='/')
				{
					st.push(item1/item2);
				}
				else 
				{
					System.out.println("invalid operand");
					System.exit(0);
				}
				
			}

	    }
	    return st.pop();
	}
	boolean isOperand(char ch)
	{
		if((ch>='a'&& ch<='z')||(ch>='A'&& ch<='Z')||(ch>='0'&& ch<='9') )
		{
			return true;
		}
		else 
		{
			return false;
		}
		
	}
	boolean isOperator(char ch)
		{
			if(ch=='+'||ch=='-'||ch=='*'||ch=='/')
			{
				return true;
			}
			else 
			{
				return false;
			}
		}
}
class Test7
{
	public static void main(String[] args) 
	{
		Pre_Evaluate ob= new Pre_Evaluate();
		Scanner sc = new Scanner(System.in);
	
        System.out.println("enter the prefix expression");
       
        String prefix= sc.nextLine();
      System.out.println("prefix evaluated result = "+ob.preEval(prefix));
    } 
}