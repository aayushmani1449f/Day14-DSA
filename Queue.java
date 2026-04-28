public class Queue<T extends Comparable<T>> {
    private LinkedList<T> linkedList;

    public Queue() {
        this.linkedList = new LinkedList<>();
    }

    public void enqueue(T data) {
        linkedList.append(data);
    }

    public void display() {
        linkedList.display();
    }
}
