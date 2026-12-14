package Vyuka.OOP.adts;

public class LinkStack<T> implements MyStack<T>{
    MyLink<T> data;

    @Override
    public void push(T item) {
        MyLink<T> curr = data;

        while(curr.getCurrent() != null){
            curr = curr.getNext();
        }

        curr.setCurrent(item);

        curr.setNext(new MyLink<T>(null));
    }

    @Override
    public T pop() {
        return null;
    }

    @Override
    public T peek() {
        return null;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }
}

class MyLink<T>{
    private MyLink<T> current;
    private MyLink<T> next;

    public MyLink(T current){
        this.current = current;
    }

    public T getNext() {
        return next;
    }

    public T getCurrent() {
        return current;
    }

    public void setCurrent(T current) {
        this.current = current;
    }

    public void setNext(T next){
        this.next = next;
    }

}
