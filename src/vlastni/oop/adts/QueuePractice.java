package vlastni.oop.adts;

import java.util.*;

public class QueuePractice {
    static void dramaticPause(int n){
        try {
            Thread.sleep(n);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static void main(String[] args) {
//        StringQueue queue = new StringQueue();
//        queue.enqueue("Test");
//        queue.enqueue("Dalsi");
//        queue.enqueue("Slovo");
//        //System.out.println(queue.peek());
//        StringQueue roulette = new StringQueue();
//
//        String onTurn;
//        while(roulette.getSize()>1){
//            //ten kdo hraje, jde z fronty ven
//            onTurn = roulette.dequeue();
//            System.out.println("Aiming at " + onTurn);
//            dramaticPause(500);
//
//            if (Math.random()>0.16) {
//                System.out.println("is lucky, this time");
//                roulette.enqueue(onTurn);
//            }
//            else {
//                System.out.println(onTurn + " is without his head");
//            }
//
//        }
//        System.out.println("Survivors: " + roulette.getSize());
//        System.out.println("The only survivor is " + roulette.peek());

        LinkedList<Player>players = new LinkedList<>();
        players.add(new Player("Karel"));
        players.add(new Player("Marel"));
        players.add(new Player("Barel"));
        players.add(new Player("Darel"));
        players.add(new Player("Farel"));

        Queue<Player>playerQueue = players;
        Player current;
        while(playerQueue.size() > 1){
            current = playerQueue.poll();
            System.out.println("Currently playing: " + current.name);
            if (Math.random()>0.16) {
                System.out.println(current.name + " is lucky this time");
                playerQueue.add(current);
            }
            else {
                System.out.println(current.name + " is out of the game");
            }
        }
        System.out.println("Winner is " + (playerQueue.poll()).name);

    }
}
class Player{
    String name;
    int score;
    public Player(String name){
        this.name = name;
        this.score = 0;
    }
    void increaseScore(int toAdd){
        score+=toAdd;
    }
}
