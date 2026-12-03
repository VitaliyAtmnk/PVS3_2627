package Vyuka.OOP.adts;

import org.w3c.dom.ls.LSOutput;

import java.sql.Struct;
import java.util.LinkedList;
import java.util.Queue;

public class QueuePractice {

    static void dramaticPause(int n){
        try {
            Thread.sleep(n);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static final String RESET = "\u001B[0m";
    public static final String CERVENA = "\u001B[31m";

    public static void main(String[] args) {
/*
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

        StringQueue roulette = new StringQueue();
        roulette.enqueue("Honza");
        roulette.enqueue("Milan");
        roulette.enqueue("Marek");
        roulette.enqueue("Bohm");
        roulette.enqueue("Jessie");
        roulette.enqueue("Horvath");

        String onTurn;
        while (roulette.getSize() > 1) {
            onTurn = roulette.dequeue();
            System.out.println(onTurn + " aiming at himself");
            dramaticPause(500);

            if (Math.random() > 0.16){
                System.out.println(onTurn + " is lucky, this time...");
                roulette.enqueue(onTurn);
            }
            else {
                System.out.println(CERVENA + onTurn + " is dead..." + RESET);
            }
        }

        System.out.println("Survivors: " + roulette.getSize());
        System.out.println("The only winner is: " + roulette.peek());

        dramaticPause(2500);
        System.out.println("Just kidding, an anvil fell on him...");
*/
        LinkedList<Player> players = new LinkedList<>();
        players.add(new Player("Honza"));
        players.add(new Player("Marek"));
        players.add(new Player("Milan"));
        players.add(new Player("Jessie"));
        players.add(new Player("Bohm"));

        Queue<Player> playerQueue = players;
        Player current;
        while (!playerQueue.isEmpty()){
            current = playerQueue.poll();
            System.out.println("Currently playing: " + current.name);
            dramaticPause(500);

            if (Math.random() > 0.16){
                System.out.println(current.name + " is lucky, this time...");
                playerQueue.offer(current);
            }
            else{
                System.out.println(CERVENA + current.name + " is dead..." + RESET);
            }
        }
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
        score += toAdd;
    }
}
