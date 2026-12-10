package vyuka.oop.adts;

//import java.util.LinkedList;
//import java.util.Queue;

public class QueuePractice {

    static void dramaticPause(int n) {
        try {
            Thread.sleep(n);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        StringQueue queue = new StringQueue();
        queue.enqueue("Test");
        queue.enqueue("Dalsi");
        queue.enqueue("slovo");
        System.out.println(queue.peek());
        queue.dequeue();
        queue.dequeue();
        queue.enqueue("Another");
        System.out.println(queue.peek());
        System.out.println(queue.getSize());

        // Russian roulette
        StringQueue roulette = new StringQueue();
        roulette.enqueue("Tobias");
        roulette.enqueue("Novotny");
        roulette.enqueue("Jerabkova");
        roulette.enqueue("Jirankova");
        roulette.enqueue("Martinková");
        roulette.enqueue("Prynich");
        roulette.enqueue("Novak");

//        roulette.enqueue("Alice");
//        roulette.enqueue("Bob");
//        roulette.enqueue("Cecil");
//        roulette.enqueue("Derek");
//        roulette.enqueue("Elise");
//        roulette.enqueue("Frank");

        String onTurn;
        while (roulette.getSize() > 1) {
            // ten kdo hraje, jde z fronty ven
            onTurn = roulette.dequeue();
            System.out.println("Aiming at " + onTurn);
            dramaticPause(500);
            // sance 1/6 PREZIL
            if (Math.random() > 0.16) {
                System.out.println(onTurn + " is lucky, this time...");
                roulette.enqueue(onTurn);
            } else {
                System.out.println(onTurn + " in now without a head...");
            }
        }
        System.out.println("Survivors " + roulette.getSize());
        System.out.println("The only winner is: " + roulette.peek());
    }

//    LinkedList<Player> players = new LinkedList<>();
//        players.add(new Player("Karel"));
//        players.add(new Player("Pepa"));
//        players.add(new Player("Franta"));
//        players.add(new Player("Mirek"));
//        players.add(new Player("Marek"));
//
//        //teoreticky linked list podporuje vsechny tyto metody
//        //je slusne vyslovne napsat, ze jde o frontu - byt je to navic
//        Queue<Player> playerQueue = players;
//
//        Player current;
//
//        //while (!playerQueue.isEmpty()){ // by zabilo vsechny :(
//        while (playerQueue.size() > 1){
//            current = playerQueue.poll();
//            System.out.println("Currently playing: " + current.name);
//            dramaticPause(500);
//
//            //prezil
//            if (Math.random() > 0.16){
//                System.out.println(current.name + " is lucky this time");
//                playerQueue.offer(current);
//            } else {
//                System.out.println(current.name + " is outta game");
//            }
//        }
//        System.out.println("Winner is " + playerQueue.poll().name);
//
//        //procvic: napiste scoreboard vsech, za kazde prezite kolo maji + 100 bodu

}

class Player {
    String name;
    int score;

    public Player(String name, int score) {
        this.name = name;
        this.score = score;
    }

    void increaseScore(int toAdd) {
        score += toAdd;
    }
}