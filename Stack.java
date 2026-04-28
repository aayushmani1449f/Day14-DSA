public class Stack<T extends Comparable<T>> {
    private LinkedList<T> linkedList;

    public Stack() {
        this.linkedList = new LinkedList<>();
    }

    public void push(T data) {
        linkedList.add(data);
    }

    public T peek() {
        if (linkedList.head != null) {
            return linkedList.head.data;
        }
        return null;
    }

    public T pop() {
        return linkedList.pop();
    }

    public boolean isEmpty() {
        return linkedList.head == null;
    }

    public void display() {
        linkedList.display();
    }
}
