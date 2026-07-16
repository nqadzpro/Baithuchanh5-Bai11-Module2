public class Solution {
    public void enQueue(Queue q, int value) {
        Node newNode = new Node(value);
        if (q.front == null) {
            q.front = q.rear = newNode;
            q.rear.link = q.front;
        } else {
            q.rear.link = newNode;
            q.rear = newNode;
            q.rear.link = q.front;
        }
    }
    public void deQueue(Queue q) {
        if (q.front == null) {
            System.out.println("Queue rỗng");
            return;
        }
        if (q.front == q.rear) {
            q.front = null;
            q.rear = null;
        } else {
            q.front = q.front.link;
            q.rear.link = q.front;
        }
    }
    public void displayQueue(Queue q) {
        if (q.front == null) {
            System.out.println("Queue rỗng");
            return;
        }
        Node temp = q.front;
        do {
            System.out.print(temp.data + " ");
            temp = temp.link;
        } while (temp != q.front);
        System.out.println();
    }
}