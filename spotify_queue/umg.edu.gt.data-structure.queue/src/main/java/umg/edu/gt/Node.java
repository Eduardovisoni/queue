package umg.edu.gt;

class Node<T> {

    T item;
    Node<T> next;

    Node(T item) {
        this.item = item;
        this.next = null;
    }
}