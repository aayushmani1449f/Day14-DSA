import org.junit.Assert;
import org.junit.Test;

public class LinkedListTest {
    @Test
    public void testSearchNode() {
        LinkedList<Integer> linkedList = new LinkedList<>();
        linkedList.append(56);
        linkedList.append(30);
        linkedList.append(70);
        Node<Integer> searchNode = linkedList.search(30);
        Assert.assertNotNull(searchNode);
        Assert.assertEquals(Integer.valueOf(30), searchNode.data);
    }

    @Test
    public void testInsertAfter() {
        LinkedList<Integer> linkedList = new LinkedList<>();
        linkedList.append(56);
        linkedList.append(30);
        linkedList.append(70);
        linkedList.insertAfter(30, 40);
        Node<Integer> searchNode = linkedList.search(40);
        Assert.assertNotNull(searchNode);
        Assert.assertEquals(Integer.valueOf(40), searchNode.data);
    }

    @Test
    public void testDeleteAndSize() {
        LinkedList<Integer> linkedList = new LinkedList<>();
        linkedList.append(56);
        linkedList.append(30);
        linkedList.append(40);
        linkedList.append(70);
        linkedList.delete(40);
        int size = linkedList.size();
        Assert.assertEquals(3, size);
        Node<Integer> searchNode = linkedList.search(40);
        Assert.assertNull(searchNode);
    }
}
