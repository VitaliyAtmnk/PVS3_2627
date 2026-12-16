package Vyuka.OOP.adts;

public class LinkStack<T> implements MyStack<T>{
    MyLink<T> data;

    @Override
    public void push(T item) {
        if (data == null) {
            data = new MyLink<>(item);
            return;
        }

        MyLink<T> curr = data;
        while (curr.getNext() != null) {
            curr = curr.getNext();
        }

        curr.setNext(new MyLink<>(item));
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
    private T current;
    private MyLink<T> next;

    public MyLink(T current){
        this.current = current;
    }

    public MyLink<T> getNext() {
        return next;
    }

    public T getCurrent() {
        return current;
    }

    public void setCurrent(T current) {
        this.current = current;
    }

    public void setNext(MyLink<T> next){
        this.next = next;
    }

}
