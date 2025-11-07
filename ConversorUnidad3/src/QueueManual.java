
public class QueueManual<T> {
    private Node<T> front, back;
    private int size;

    public QueueManual() {
        front = back = null;
        size = 0;
    }

    public void enqueue(T value) {
        Node<T> newNode = new Node<>(value);
        if (isEmpty()) {
            front = back = newNode;
        } else {
            back.next = newNode;
            back = newNode;
        }
        size++;
    }

    public T dequeue() {
        if (isEmpty()) throw new RuntimeException("Error: La cola está vacía");
        T value = front.data;
        front = front.next;
        if (front == null) back = null;
        size--;
        return value;
    }

    public T front() {
        if (isEmpty()) throw new RuntimeException("Error: La cola está vacía");
        return front.data;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int size() {
        return size;
    }

    public void clear() {
        front = back = null;
        size = 0;
    }
}
