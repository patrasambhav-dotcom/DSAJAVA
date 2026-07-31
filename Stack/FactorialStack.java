import java.util.*;

class MyStack
{
    int top;
    int arr[];
    int max;

    MyStack(int max)
    {
        this.max = max;
        arr = new int[max];
        top = -1;
    }

    void push(int ele)
    {
        if(top == max - 1)
        {
            System.out.println("Stack Overflow");
            return;
        }
        top++;
        arr[top] = ele;
    }

    int pop()
    {
        if(top == -1)
        {
            System.out.println("Stack Underflow");
            return -1;
        }

        int item = arr[top];
        top--;
        return item;
    }

    boolean isEmpty()
    {
        return top == -1;
    }
}

class FactorialStack
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int no = sc.nextInt();

        MyStack s = new MyStack(no);

        
        for(int i = no; i >= 1; i--)
        {
            s.push(i);
        }

        int fact = 1;
        while(!s.isEmpty())
        {
            fact = fact * s.pop();
        }

        System.out.println("Factorial of " +no+" = " + fact);
    }
}