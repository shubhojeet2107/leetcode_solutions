public class MyCircularQueue {
    int[] queue;
    int front; int rear; int size;

    MyCircularQueue(int k) {
        queue = new int[k];
    }

    int Front(){
        if(isEmpty()) return -1;
        return queue[front];
    }

    int Rear(){
        if (isEmpty()) return -1;
        return queue[(rear - 1 + queue.length) % queue.length];
    }

    boolean isEmpty(){
        return size == 0;
    }

    boolean isFull(){
        return size == queue.length;
    }

    boolean enQueue(int value){
        if(isFull()) return false;

        queue[rear++] = value;
        size++;
        rear = (rear % queue.length);
        return true;
    }

    boolean deQueue(){
        if(isEmpty()) return false;

        queue[front] = -1;
        front++;
        size--;
        front = (front%queue.length);
        return true;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */