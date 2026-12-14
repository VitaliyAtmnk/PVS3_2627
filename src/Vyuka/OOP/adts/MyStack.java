package Vyuka.OOP.adts;

public interface MyStack<T> {
    void push(T item);
    T pop();
    T peek();
    boolean isEmpty();
}