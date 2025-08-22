import java.util.List;
import java.util.ArrayList; // import the ArrayList class

public class LinkedListDeque61B<T> implements Deque61B<T>{
    private class Node {
        public Node prev;
        public Node next;
        public T value;
        public Node(T i, Node p, Node n) {
            value = i;
            prev = p;
            next = n;
        }
    }
    private Node sentinel;
    private int size;

    public LinkedListDeque61B() {
        sentinel = new Node(null, null,null);
        sentinel.next = sentinel;
        sentinel.prev = sentinel;
        size = 0;
    }
    @Override
    public void addFirst(T x) {
        Node newFirst = new Node(x, sentinel, sentinel.next);
        sentinel.next.prev = newFirst;
        sentinel.next = newFirst;
        size = size + 1;
    }

    @Override
    public void addLast(T x) {
        Node newLast = new Node(x, sentinel.prev,sentinel);
        sentinel.prev.next = newLast;
        sentinel.prev = newLast;
        size = size + 1;
    }

    @Override
    public List<T> toList() {
        List<T> returnList = new ArrayList<>();
        if (this.size == 0) return returnList;
        Node p = sentinel.next;
        while (p!=null && p != sentinel) {
            returnList.add(p.value);
            p = p.next;
        }
        return returnList;
    }

    @Override
    public boolean isEmpty() {
        if (size == 0) return true;
        return false;
    }

    @Override
    public int size() {
        return this.size;
    }

    @Override
    public T removeFirst() {
        if (size == 0) return null;
        Node first = sentinel.next;
        sentinel.next = first.next;
        if (first.next != sentinel) {
            first.next.prev = sentinel;
        }
        first.prev = null;
        first.next = null;
        size = size - 1;
        return first.value;
    }

    @Override
    public T removeLast() {
        if (size == 0) return null;
        Node last = sentinel.prev;
        T returnVal = last.value;
        last.prev.next = sentinel;
        sentinel.prev = last.prev;
        size = size - 1;
        return returnVal;
    }

    @Override
    public T get(int index) {
        if (index + 1 > this.size || index < 0) return null;
        int i = -1;
        Node p = sentinel;
        while (i < index) {
            i = i + 1;
            p = p.next;
        }
        return p.value;
    }

    public Node getNodeRecursive(int index) {
        if (size == 0) return null;
        if (index == 0) return sentinel.next;
        if (index > 0 && index < size) return getNodeRecursive(index - 1).next;
        return null;
    }

    @Override
    public T getRecursive(int index) {
        if (size == 0) return null;
        if (index == 0) return sentinel.next.value;
        if (index > 0 && index < size) return getNodeRecursive(index).value;
        return null;
    }
}
