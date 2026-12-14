package vlastni.oop.adts.generics;



public class GenericLink<T> {
    T data;
    public GenericLink<T> next;
    void printLink(){
        T type = data;
        GenericLink<T> curr = this;
        while(curr.next != null){
            System.out.printf("|data %s -> ",curr.data.toString()); //zlo jako v C
            curr = curr.next;
        }
        System.out.print("|data: " + curr.data.toString() + "|");
    }

    public void setData(T data) {
        this.data = data;
    }

    public void setNext(GenericLink<T> next) {
        this.next = next;
    }
}
 class MyQueue<E> {
    GenericLink<E> first, last;

    //je vubec kontruktor treba?
    //slusne ano, neni nutne

    void enqueue(E toAdd){
        //2 varianty, fronta uz neco ma, nebo je prazdna
        GenericLink<E> link = new GenericLink<>();
        link.data = toAdd;

        //pripad 1, fronta je prazdna
        if (first == null){
            first = link;
        } else { //pripad 2: ve fronte uz nekdo je
            last.next = link;
        }
        last = link;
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
        if (first == null) {
            return  null;
        }
        return first.data;
    }
    int getSize(){
        int sizeCounter = 1;
        GenericLink<E> helper = first;
        if (helper == null) {
            return sizeCounter;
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

     public static void main(String[] args) {
         MyQueue<Integer>integerQueue = new MyQueue<>();
         integerQueue.enqueue(3);
         integerQueue.enqueue(4);
         integerQueue.enqueue(5);
         integerQueue.enqueue(6);
         integerQueue.enqueue(7);
         integerQueue.enqueue(8);
         integerQueue.first.printLink();

         MyQueue<String> stringMyQueue = new MyQueue<>();

     }
}



