package vyuka.oop.adts.generics;

public class GenericLink<T> {
    T data;
    GenericLink<T> next;

    void printLink() {
        GenericLink<T> curr = this;
        while(curr.next != null) {
            System.out.printf("|data: %s| -> ", curr.data.toString());
            curr = curr.next;
        }

        System.out.printf("|data: " + curr.data.toString() + "| ");
    }

    public static void main(String[] args) {
        MyQueue<Integer> integerQueue = new MyQueue<>();
        integerQueue.enqueue(3);
        integerQueue.enqueue(2);
        integerQueue.enqueue(6);
        integerQueue.enqueue(1);

        integerQueue.first.printLink();
        System.out.println();

        MyQueue<String> stringQueue = new MyQueue<>();
        stringQueue.enqueue("Honza");
        stringQueue.enqueue("Pepa");
        stringQueue.enqueue("Karel");
        stringQueue.enqueue("Bartoloměj");
        stringQueue.enqueue("Charizard");

        stringQueue.first.printLink();
    }
}

class MyQueue<E> {
    GenericLink<E> first, last;

    // je vubec konstruktor potreba?
    // slusne ano, neni nutne

    void enqueue(E toAdd) {
        // 2 varianty, fronta uz neco ma, nebo je prazdna

        GenericLink<E> link = new GenericLink<>();
        link.data = toAdd;

        // pripad 1, fronta je prazdna
        if(first == null) first = link;
        else {
            // pripad 2, ve fronte uz nekdo je
            last.next = link;
        }
        last = link;
    }

    E dequeue() {
        if(first == null) return null;
        E toReturn = first.data;
        first = first.next;
        return toReturn;
    }

    int getSize() {
        int sizeCounter = 1;
        GenericLink<E> helper = first;
        if(helper == null) return sizeCounter;

        // dokud vedle tebe neco je...
        while(helper.next != null) {
            sizeCounter++;
            helper = helper.next;
        }

        return sizeCounter;
    }

    boolean isEmpty() {
        return first == null;
    }

    E peek() {
        if(first == null) return null;
        return first.data;
    }
}