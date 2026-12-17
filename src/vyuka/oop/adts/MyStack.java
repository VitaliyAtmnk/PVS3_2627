package vyuka.oop.adts;

public interface MyStack<E> {

    void push(E item);
    // TODO: Chtělo by nějak mít možnost vracet různé datové typy
    E pop();
    E peek();
    boolean isEmpty();

}
