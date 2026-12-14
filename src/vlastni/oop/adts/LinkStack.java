package vlastni.oop.adts;


import vlastni.oop.adts.generics.GenericLink;

public class LinkStack <T> implements MyStack<T> {
    GenericLink<T> data;

    @Override
     void push(T toAdd) {
        // 1. vzít MyLink
        GenericLink<T> curr = data;

        // 2. zkontrolovat, jestli je v něm místo
        while(((GenericLink<T>) curr).next != null){
            curr = curr.next;
        }

        // 3. Pokud je prázdný, přidáme hodnotu
        curr.setData(toAdd);

        // 4. Vytvořím prázdného souseda
        curr.setNext(new GenericLink<T>());
    }




    @Override
    public String pop() {
        return "";
    }

    @Override
    public String peek() {
        return "";
    }

    @Override
    public boolean isEmpty() {
        return false;
    }
}

class MyLink{
    private String current;
    private MyLink next;

    public MyLink(String current){
        this.current = current;
    }

    public MyLink getNext() {
        return next;
    }

    public String getCurrent() {
        return current;
    }

    public void setCurrent(String current) {
        this.current = current;
    }

    public void setNext(MyLink next){
        this.next = next;
    }
}