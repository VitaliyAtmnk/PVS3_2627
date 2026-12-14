package vyuka.oop.adts;

public class LinkStack<E> implements MyStack<E>{
    MyLink data;

    @Override
    public void push(E item) {
        // 1. vzít MyLink
        MyLink curr = data;

        // 2. zkontrolovat, jestli je v něm místo
        while (curr.getCurrent() != null) curr = curr.getNext();

        // 3. Pokud je prázdný, přidáme hodnotu
        curr.setCurrent(item);

        // 4. Vytvořím prázdného souseda
        curr.setNext(new MyLink(null));
    }

    @Override
    public E pop() {
        return null;
    }

    @Override
    public E peek() {
        return null;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }
}

class MyLink<E> {
    private E current;
    private MyLink next;

    public MyLink(E current) {
        this.current = current;
    }

    public E getCurrent() {
        return current;
    }

    public MyLink getNext() {
        return next;
    }

    public void setCurrent(E current) {
        this.current = current;
    }

    public void setNext(MyLink next) {
        this.next = next;
    }
}