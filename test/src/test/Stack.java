package test;

public class Stack {
    
      private int arr[];

    private int top;

    private int capacity;
    
    Stack(int size) {

        arr = new int[size];
        capacity = size;
        top = -1;
    }


    public void push(int x) {
        if (isFull()) {
            System.out.println("Stack OverFlow");


        }


        arr[++top] = x;
    }


    public int pop() {


        if (isEmpty()) {
            System.out.println("STACK EMPTY");

        }


        return arr[top--];
    }


    public int getSize() {
        return top + 1;
    }


    public Boolean isEmpty() {
        return top == -1;
    }

    public Boolean isFull() {
        return top == capacity - 1;
    }

    public void printStack() {
        for (int i = 0; i <= top; i++) {
            System.out.print(arr[i] + " ");
        }
    }
public void deleteElmente (int x){
    for (int i = 0; i < top-1; i++) {
        
    }
}
}
