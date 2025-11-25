import java.util.*;

public class TwoWayLinkedList<E> implements MyList<E> {
    private Node<E> head;
    private Node<E> tail;
    private int size = 0;

    public TwoWayLinkedList() {
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean add(E e) {
        Node<E> newNode = new Node<>(e);
        if (head == null) { 
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.previous = tail;
            tail = newNode;
        }
        size++;
        return true;
    }

    @Override
    public void add(int index, E e) {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException();
        Node<E> newNode = new Node<>(e);
        if (index == 0) {
            if (head != null) {
                newNode.next = head;
                head.previous = newNode;
            }
            head = newNode;
            if (tail == null) tail = head;
        } else if (index == size) {
            tail.next = newNode;
            newNode.previous = tail;
            tail = newNode;
        } else {
            Node<E> current = getNode(index);
            Node<E> prev = current.previous;
            prev.next = newNode;
            newNode.previous = prev;
            newNode.next = current;
            current.previous = newNode;
        }
        size++;
    }

    @Override
    public E get(int index) {
        return getNode(index).element;
    }

    @Override
    public E remove(int index) {
        Node<E> node = getNode(index);
        Node<E> prev = node.previous;
        Node<E> next = node.next;

        if (prev != null) prev.next = next;
        else head = next;

        if (next != null) next.previous = prev;
        else tail = prev;

        size--;
        return node.element;
    }

    private Node<E> getNode(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        Node<E> current;
        if (index < size / 2) { 
            current = head;
            for (int i = 0; i < index; i++) current = current.next;
        } else { 
            current = tail;
            for (int i = size - 1; i > index; i--) current = current.previous;
        }
        return current;
    }

    @Override
    public java.util.ListIterator<E> listIterator() {
        return new LinkedListIterator(0);
    }

    @Override
    public java.util.ListIterator<E> listIterator(int index) {
        return new LinkedListIterator(index);
    }

    
    private class LinkedListIterator implements java.util.ListIterator<E> {
        private Node<E> nextNode;
        private Node<E> lastReturned;
        private int nextIndex;

        public LinkedListIterator(int index) {
            if (index < 0 || index > size) throw new IndexOutOfBoundsException();
            nextNode = (index == size) ? null : getNode(index);
            nextIndex = index;
        }

        @Override
        public boolean hasNext() {
            return nextIndex < size;
        }

        @Override
        public E next() {
            if (!hasNext()) throw new NoSuchElementException();
            lastReturned = nextNode;
            nextNode = nextNode.next;
            nextIndex++;
            return lastReturned.element;
        }

        @Override
        public boolean hasPrevious() {
            return nextIndex > 0;
        }

        @Override
        public E previous() {
            if (!hasPrevious()) throw new NoSuchElementException();
            if (nextNode == null) nextNode = tail;
            else nextNode = nextNode.previous;
            lastReturned = nextNode;
            nextIndex--;
            return lastReturned.element;
        }

        @Override
        public int nextIndex() {
            return nextIndex;
        }

        @Override
        public int previousIndex() {
            return nextIndex - 1;
        }

        @Override
        public void remove() {
            if (lastReturned == null) throw new IllegalStateException();
            Node<E> prev = lastReturned.previous;
            Node<E> next = lastReturned.next;

            if (prev != null) prev.next = next;
            else head = next;

            if (next != null) next.previous = prev;
            else tail = prev;

            if (nextNode == lastReturned) nextNode = next;

            size--;
            lastReturned = null;
        }

        @Override
        public void set(E e) {
            if (lastReturned == null) throw new IllegalStateException();
            lastReturned.element = e;
        }

        @Override
        public void add(E e) {
            Node<E> newNode = new Node<>(e);
            Node<E> prev = (nextNode == null) ? tail : nextNode.previous;

            newNode.next = nextNode;
            newNode.previous = prev;

            if (prev != null) prev.next = newNode;
            else head = newNode;

            if (nextNode != null) nextNode.previous = newNode;
            else tail = newNode;

            nextIndex++;
            size++;
            lastReturned = null;
        }
    }
}
