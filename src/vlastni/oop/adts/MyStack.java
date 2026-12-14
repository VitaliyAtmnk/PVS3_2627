package vlastni.oop.adts;

public interface MyStack<T> {
    void push(T toAdd);
    T pop();
    T peek();
    boolean isEmpty();

}
