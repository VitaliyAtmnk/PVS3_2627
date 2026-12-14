package Vyuka.OOP.adts.generics;

public class GenericLink<T> {
    T data;
    GenericLink<T> next;

    void PrintLink(){
        GenericLink<T> curr = this;
        while (curr.next != null){
            System.out.printf("|data: %s| -> ", curr.data.toString());
            curr = curr.next;
        }
        System.out.println("|data: " + curr.data.toString() + "|");
    }

    public static void main(String[] args) {
        MyQueue<Integer> integerQueue = new MyQueue<>();
        integerQueue.enqueue(3);
        integerQueue.enqueue(2);
        integerQueue.enqueue(6);
        integerQueue.enqueue(1);

        integerQueue.first.PrintLink();

        MyQueue<String> stringQueue = new MyQueue<>();
        stringQueue.enqueue("Honza");
        stringQueue.enqueue("Bohm");
        stringQueue.enqueue("Komorous");
        stringQueue.enqueue("Dedek");

        stringQueue.first.PrintLink();
    }
}

class MyQueue<E> {
    GenericLink<E> first, last;

    void enqueue(E toAdd){
        GenericLink<E> link = new GenericLink<>();
        link.data = toAdd;

        if (first == null){
            first = link;
            last = link;
        }
        else {
            last.next = link;
            last = link;
        }
    }

    E dequeue(){
        if (first == null){
            return null;
        }

        E toReturn = first.data;
        first = first.next;
        return toReturn;
    }

    E peek(){
        if (first == null){
            return null;
        }
        return first.data;
    }

    int getSize(){
        int sizeCounter = 1;
        GenericLink<E> helper = first;

        if (helper == null){
            return 0;
        }

        while (helper.next != null){
            sizeCounter++;
            helper = helper.next;
        }
        return sizeCounter;
    }

    boolean isEmpty(){
        return first == null;
    }
}
