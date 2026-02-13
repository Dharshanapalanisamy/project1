class Stack {
    Node top = null;
    class Node {
        int data;
        Node next;
    }
    void push(int val) {
        Node newNode = new Node();
        newNode.data = val;
        newNode.next = top;
        top = newNode;
    }
    void pop() {
        if (top == null) {
            System.out.println("Stack Underflow");
        } else {
           System.out.println("Popped: " + top.data);
            top = top.next;
        }
    }
    void peek() {
        if (top == null)
            System.out.println("Stack is empty");
        else
            System.out.println("Top: " + top.data);
    }
    void display() {
        Node temp = top;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}
public class stack {
    public static void main(String[] args) {
        Stack s = new Stack();

        s.push(10);
        s.push(20);
        s.push(30);
        s.display(); // 30 20 10

        // stack.peek();    // Top: 30
        // stack.pop();     // Popped: 30
        // stack.display(); // 20 10
    }
}