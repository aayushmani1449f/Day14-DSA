public class Queue<T extends Comparable<T>> {
    private LinkedList<T> linkedList;

    public Queue() {
        this.linkedList = new LinkedList<>();
    }

    public void enqueue(T data) {
        linkedList.append(data);
    }

    public T dequeue() {
        return linkedList.pop();
    }

    public boolean isEmpty() {
        return linkedList.head == null;
    }

    public void display() {
        linkedList.display();
    }
}
