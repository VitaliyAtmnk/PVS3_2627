package Vyuka.OOP.adts;


public class StringStack<T> implements MyStack<T> {
    public T[] data;
    int freeIndex; //'top'

    private static final int BASE_SIZE = 16;

    StringStack(){
        data = (T[]) new Object[BASE_SIZE];
        freeIndex = 0;
    }

    @Override
    public void push(T toAdd) {
        if(freeIndex == data.length){
            expandArray();
        }

        data[freeIndex] = toAdd;
        freeIndex++;
    }

    private void expandArray(){
        T[] newPole = (T[]) new Object[data.length * 2];

        for (int i = 0; i < data.length; i++) {
            newPole[i] = data[i];
        }

        data = newPole;
    }

    @Override
    public T pop() {
        if (isEmpty()) {
            return null;
        } else {
            freeIndex--;
            return data[freeIndex];
        }
    }

    @Override
    public T peek() {
        if(isEmpty()){
            return null;
        }

        return data[freeIndex - 1];
    }

    @Override
    public boolean isEmpty() {
        return freeIndex == 0;
    }

    public static void main(String[] args) {
        StringStack test = new StringStack();
        test.push("Test");
        test.push("world");
        System.out.println(test.pop());
        test.push("example");
        System.out.println(test.peek());
        System.out.println(test.pop());

        StringStack studenti3E = new StringStack();
        studenti3E.push("Honza A.");
        studenti3E.push("Honza B.");
        studenti3E.push("Honza C.");
        studenti3E.push("Honza D.");

        System.out.println(studenti3E.pop());

        for (int i = 0; i < 100_000; i++) {
            test.push("Hippopotomonstrosequlepedaliophobia");
        }

        System.out.println(test.data.length);
    }
}
