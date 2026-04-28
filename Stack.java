public class Stack<T extends Comparable<T>> {
    private LinkedList<T> linkedList;

    public Stack() {
        this.linkedList = new LinkedList<>();
    }

    public void push(T data) {
        linkedList.add(data);
    }

    public void display() {
        linkedList.display();
    }
}
