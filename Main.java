public class Main {
    public static void main(String[] args) {
        System.out.println("UC2: Add elements to LinkedList");
        LinkedList<Integer> linkedList = new LinkedList<>();
        linkedList.add(70);
        linkedList.add(30);
        linkedList.add(56);
        System.out.println("UC3: Append elements to LinkedList");
        LinkedList<Integer> linkedList2 = new LinkedList<>();
        linkedList2.append(56);
        linkedList2.append(30);
        linkedList2.append(70);
        linkedList2.display();

        System.out.println("UC4: Insert 30 between 56 and 70");
        LinkedList<Integer> linkedList3 = new LinkedList<>();
        linkedList3.append(56);
        linkedList3.append(70);
        linkedList3.insertAfter(56, 30);
        linkedList3.display();

        System.out.println("UC5: Delete the first element");
        LinkedList<Integer> linkedList4 = new LinkedList<>();
        linkedList4.append(56);
        linkedList4.append(30);
        linkedList4.append(70);
        linkedList4.pop();
        linkedList4.display();

        System.out.println("UC6: Delete the last element");
        LinkedList<Integer> linkedList5 = new LinkedList<>();
        linkedList5.append(56);
        linkedList5.append(30);
        linkedList5.append(70);
        linkedList5.popLast();
        linkedList5.display();

        System.out.println("UC10: Create Ordered Linked List in ascending order");
        SortedLinkedList<Integer> sortedLinkedList = new SortedLinkedList<>();
        sortedLinkedList.add(56);
        sortedLinkedList.add(30);
        sortedLinkedList.add(40);
        sortedLinkedList.add(70);
        sortedLinkedList.display();
    }
}
