public class LinkedList<T extends Comparable<T>> {
    public Node<T> head;
    public Node<T> tail;

    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
    }

    public void append(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    public void insertAfter(T searchData, T insertData) {
        Node<T> searchedNode = search(searchData);
        if (searchedNode != null) {
            Node<T> newNode = new Node<>(insertData);
            newNode.next = searchedNode.next;
            searchedNode.next = newNode;
            if (newNode.next == null) {
                tail = newNode;
            }
        }
    }

    public T pop() {
        if (head == null) {
            return null;
        }
        T poppedData = head.data;
        head = head.next;
        return poppedData;
    }

    public T popLast() {
        if (head == null) {
            return null;
        }
        if (head.next == null) {
            T poppedData = head.data;
            head = null;
            tail = null;
            return poppedData;
        }
        Node<T> temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        T poppedData = temp.next.data;
        temp.next = null;
        tail = temp;
        return poppedData;
    }

    public Node<T> search(T searchData) {
        Node<T> temp = head;
        while (temp != null) {
            if (temp.data.equals(searchData)) {
                return temp;
            }
            temp = temp.next;
        }
        return null;
    }

    public void delete(T data) {
        if (head == null) {
            return;
        }
        if (head.data.equals(data)) {
            head = head.next;
            if (head == null) {
                tail = null;
            }
            return;
        }
        Node<T> temp = head;
        while (temp.next != null) {
            if (temp.next.data.equals(data)) {
                temp.next = temp.next.next;
                if (temp.next == null) {
                    tail = temp;
                }
                return;
            }
            temp = temp.next;
        }
    }

    public int size() {
        int count = 0;
        Node<T> temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    public void display() {
        Node<T> temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }
}
