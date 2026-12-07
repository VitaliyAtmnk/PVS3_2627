package PRG.OOP.ADTS;

public class StringQueue {
    QueueLink first, last;

    void enqueue(String toAdd) {

        QueueLink link = new QueueLink();
        link.data = toAdd;

        if (first == null) {

            first = link;
            last = link;
        }

        else {

            last.next = link;
            last = link;
        }
    }

    String dequeue() {

        if (first == null) {

            return null;
        }

        String toReturn = first.data;
        first = first.next;
        return toReturn;
    }

    String peek() {

        if (first == null) return null;
        return first.data;
    }

    int getSize() {

        int counter = 1;

        QueueLink iterator = first;

        if (iterator == null) return 0;

        while (iterator.next != null) {

            counter++;
            iterator = iterator.next;
        }

        return counter;
    }
}

class QueueLink {

    String data;
    QueueLink next;
}