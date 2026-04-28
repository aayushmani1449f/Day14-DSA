public class StackQueueMain {
    public static void main(String[] args) {
        System.out.println("Stack and Queue Operations");
        System.out.println("UC1: Create a Stack of 56->30->70");
        Stack<Integer> stack = new Stack<>();
        stack.push(70);
        stack.push(30);
        stack.push(56);
        stack.display();

        System.out.println("UC2: Peak and pop from the Stack till it is empty");
        while (!stack.isEmpty()) {
            System.out.println("Peek: " + stack.peek());
            System.out.println("Pop: " + stack.pop());
            stack.display();
        }

        System.out.println("UC3: Create a Queue of 56->30->70");
        Queue<Integer> queue = new Queue<>();
        queue.enqueue(56);
        queue.enqueue(30);
        queue.enqueue(70);
        queue.display();

        System.out.println("UC4: Dequeue from the beginning");
        while (!queue.isEmpty()) {
            System.out.println("Dequeue: " + queue.dequeue());
            queue.display();
        }
    }
}
