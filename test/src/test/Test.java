package test;

public class Test {

    public static void main(String[] args) {

        Stack stack= new Stack(5);
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        stack.deleteElmente(3);
        stack.printStack();
        
    }
         private static void deleteElement(Stack stack, int k) {
int z=stack.getSize();
        int[] x=new int[z-1];

        for(int i= 0;i<z-k;i++)
            x[i]=stack.pop(); // 1 2 3 4 5
        stack.pop();

        for(int i=z-k;i<x.length;i++)
            x[i]=stack.pop();
        for(int i=x.length-1;i>=0;i--)
           stack.push(x[i]);


    }


    }

    

