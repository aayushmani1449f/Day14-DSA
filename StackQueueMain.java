public class StackQueueMain {
    public static void main(String[] args) {
        System.out.println("Stack and Queue Operations");
        System.out.println("UC1: Create a Stack of 56->30->70");
        Stack<Integer> stack = new Stack<>();
        stack.push(70);
        stack.push(30);
        stack.push(56);
        stack.display();
    }
}
