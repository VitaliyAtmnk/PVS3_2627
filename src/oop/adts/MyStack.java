package oop.adts;

public interface MyStack {
    void push(String item);

    void push(Object toAdd);

    // TODO: Chtělo by nějak mít možnost vracet různe datové typy
    String pop();
    String peek();
    boolean isEmpty();
}
