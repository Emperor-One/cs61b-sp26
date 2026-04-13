import java.util.List;
import java.util.ArrayList;

public class LinkedListDeque61B<T> implements Deque61B<T> {
    private Node sentinel;
    private int size;

    private class Node {
        T item;
        Node prev;
        Node next;

        Node (T item, Node prev, Node next) {
            this.item = item;
            this.prev = prev;
            this.next = next;
        }
    }

    public LinkedListDeque61B() {
        sentinel = new Node(null, null, null);
        sentinel.next  = sentinel;
        sentinel.prev = sentinel;
    }

    @Override
    public void addFirst(T x) {
        Node first =  new Node(x, sentinel, sentinel.next);
        sentinel.next.prev = first;
        sentinel.next = first;
        size += 1;
    }

    @Override
    public void addLast(T x) {
        Node last = new Node(x, sentinel.prev, sentinel);
        sentinel.prev.next = last;  
        sentinel.prev = last;
        size += 1;
    }

    @Override
    public T get(int index) {
        Node current = sentinel.next;
        while (index != 0 && current != sentinel) {
            index -= 1;
            current = current.next;
        }

        return current.item;
    }

    @Override
    public T getFirst() {
        return sentinel.next.item;
    }

    @Override
    public T getLast() {
        return sentinel.prev.item;
    }

    private T getRecursive(int index, Node current) {
        if (index == 0 || current == sentinel) {
            return current.item;
        }
        return getRecursive(index - 1, current.next);
    }

    @Override
    public T getRecursive (int index) {
        return getRecursive(index, sentinel.next);
    }


    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public T removeFirst() {
        T removedItem = sentinel.next.item;
        sentinel.next = sentinel.next.next;
        sentinel.next.prev = sentinel;
        size = !isEmpty() ? size - 1 : 0;
        return removedItem;
    }

    @Override
    public T removeLast() {
        T removedItem = sentinel.prev.item;
        sentinel.prev = sentinel.prev.prev;
        sentinel.prev.next = sentinel;
        size = !isEmpty() ? size - 1 : 0;
        return removedItem;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public List<T> toList() {
        List<T> returnList = new ArrayList<>();
        Node current = sentinel.next;
        while (current != sentinel) {
            returnList.add(current.item);
            current = current.next;
        }
        return returnList;
    }

    public static void main() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addLast(0); // [0]
        lld.addFirst(1); // [1, 0]
        lld.addFirst(-1); // [-1, 1, 0]
    }
}
