package PRG.OOP.ADTS;

public class QueuePractice {

    static void main() {

        StringQueue roulette = new StringQueue();
        roulette.enqueue("Six");
        roulette.enqueue("Seven");
        roulette.enqueue("Hruska");
        roulette.enqueue("Japko");
        roulette.enqueue("Julie");
        roulette.enqueue("Vorech");

        String onTurn = "";

        while (roulette.getSize() > 1) {

            onTurn = roulette.dequeue();
            System.out.println("Aiming at " + onTurn);

            if (Math.random() > 0.16) {

                System.out.println(onTurn + "Was lucky this time");
                roulette.enqueue(onTurn);
            }

            else {

                System.out.println(onTurn + "Was not lucky...");
                roulette.dequeue();
            }
        }
    }
}