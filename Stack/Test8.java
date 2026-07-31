import java.util.*;

class StackInt
{
    int top = -1;
    int arr[] = new int[100];

    void push(int x)
    {
        arr[++top] = x;
    }

    int pop()
    {
        return arr[top--];
    }

    int peek()
    {
        return arr[top];
    }

    boolean empty()
    {
        return top == -1;
    }
}

class StackChar
{
    int top = -1;
    char arr[] = new char[100];

    void push(char ch)
    {
        arr[++top] = ch;
    }

    char pop()
    {
        return arr[top--];
    }

    char peek()
    {
        return arr[top];
    }

    boolean empty()
    {
        return top == -1;
    }
}

class InfixEvaluate
{
    Scanner sc = new Scanner(System.in);

    int priority(char ch)
    {
        if(ch=='+' || ch=='-')
            return 1;
        if(ch=='*' || ch=='/')
            return 2;
        return 0;
    }

    int calculate(int a,int b,char op)
    {
        if(op=='+')
            return a+b;
        else if(op=='-')
            return a-b;
        else if(op=='*')
            return a*b;
        else
            return a/b;
    }

    int evaluate(String s)
    {
        StackInt operand = new StackInt();
        StackChar operator = new StackChar();

        operator.push('#');      

        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);

            if(ch==' ')
                continue;

        
            if(Character.isDigit(ch))
            {
                int num=0;

                while(i<s.length() && Character.isDigit(s.charAt(i)))
                {
                    num=num*10+(s.charAt(i)-'0');
                    i++;
                }

                operand.push(num);
                i--;
            }

            else if(Character.isLetter(ch))
            {
                System.out.print("Enter value of "+ch+" : ");
                int x=sc.nextInt();
                operand.push(x);
            }

            
            else if(ch=='(')
            {
                operator.push(ch);
            }

            
            else if(ch==')')
            {
                while(operator.peek()!='(')
                {
                    char op=operator.pop();

                    int op2=operand.pop();
                    int op1=operand.pop();

                    operand.push(calculate(op1,op2,op));
                }

                operator.pop();      
            }

            
            else
            {
                while(operator.peek()!='#' &&
                      operator.peek()!='(' &&
                      priority(operator.peek())>=priority(ch))
                {
                    char op=operator.pop();

                    int op2=operand.pop();
                    int op1=operand.pop();

                    operand.push(calculate(op1,op2,op));
                }

                operator.push(ch);
            }
        }

        
        while(operator.peek()!='#')
        {
            char op=operator.pop();

            int op2=operand.pop();
            int op1=operand.pop();

            operand.push(calculate(op1,op2,op));
        }

        
        return operand.pop();
    }
}

class Test8
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter Infix Expression:");
        String s=sc.nextLine();

        InfixEvaluate ob=new InfixEvaluate();

        System.out.println("Result = "+ob.evaluate(s));
    }
}