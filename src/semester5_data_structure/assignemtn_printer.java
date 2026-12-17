
package semester5_data_structure;

public class assignemtn_printer<T> {

    private int front, rear, count;
    private static final int DEFAULT_CAPACITY = 4;
    private T[] queue;

    public assignemtn_printer() {
        front = rear = count = 0;
        queue = (T[]) new Object[DEFAULT_CAPACITY];
    }

    // ENQUEUE
    public void enqueue(T element) {

        if (isFull())
            expandCapacity();

        queue[rear] = element;
        rear = (rear + 1) % queue.length;
        count++;
    }

    // EXPAND CAPACITY
    public void expandCapacity() {

        T[] larger = (T[]) new Object[queue.length * 2];

        for (int i = 0; i < count; i++) {
            larger[i] = queue[front];
            front = (front + 1) % queue.length;
        }

        front = 0;
        rear = count;
        queue = larger;
    }

    // DEQUEUE
    public T dequeue() {

        if (isEmpty()) {
            System.out.println("Queue is Empty!");
            return null;
        }

        T removedElement = queue[front];

        queue[front] = null;
        front = (front + 1) % queue.length;
        count--;

        return removedElement;
    }

    // ISEMPTY
    public boolean isEmpty() {
        return count == 0;
    }

    // SIZE
    public int size() {
        return count;
    }

    // DISPLAY ALL
    public void displayAll() {

        if (isEmpty()) {
            System.out.println("Queue is Empty!");
            return;
        }

        int index = front;

        for (int i = 0; i < count; i++) {
            System.out.println(queue[index]);
            index = (index + 1) % queue.length;
        }
    }

    // ISFULL
    public boolean isFull() {
        return count == queue.length;
    }

    // FIRST
    public T first() {

        if (isEmpty()) {
            System.out.println("Queue is Empty!");
            return null;
        }

        return queue[front];
    }

    // CAPACITY
    public int capacity() {
        return queue.length;
    }
}

