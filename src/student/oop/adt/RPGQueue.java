package student.oop.adt;

import java.util.LinkedList;
import java.util.Queue;

class Character {
    String name;
    int health;
    int attack;

    public Character(String name, int health, int attack) {
        this.name = name;
        this.health = health;
        this.attack = attack;
    }

    /**
     * Postava se pokusi zautocit na jinou
     *
     * @param opponent postava, na kterou je utoceno
     */
    public void attack(Character opponent) {
        //TO-DO: doplnit telo
        opponent.health = opponent.health - this.attack;
    }

    public boolean isAlive() {
        return health > 0;
    }

    @Override
    public String toString() {
        return name + " (HP: " + health + ", Attack: " + attack + ")";
    }
}

public class RPGQueue {
    public static void main(String[] args) {
        Queue<Character> team1 = new LinkedList<>();
        Queue<Character> team2 = new LinkedList<>();

        team1.add(new Character("Warrior", 50, 10));
        team1.add(new Character("Mage", 30, 15));
        team1.add(new Character("Rogue", 40, 12));

        team2.add(new Character("Goofy Bear", 55, 8));
        team2.add(new Character("Spider", 15, 14));
        team2.add(new Character("AnotherSpider", 15, 14));
        team2.add(new Character("Wolf", 45, 10));

        System.out.println("Starting Battle!");
        System.out.println("Team 1: " + team1);
        System.out.println("Team 2: " + team2);

        //dokud v obou tymech nekdo jo, bojuje se, nez jeden tym je prazdny
        while (!team1.isEmpty() && !team2.isEmpty()) {
            //Smycka souŁboje
            Character attacker = team1.peek();
            Character defender = team2.peek();
            attacker.attack(defender);
            if (!defender.isAlive()) team2.poll();
            System.out.println(attacker.name +" deals " + defender.name +" " + attacker.attack + " damage");

            if (team1.isEmpty() || team2.isEmpty()) break;

            Character attacker2 = team2.peek();
            Character defender2 = team1.peek();
            attacker.attack(defender2);
            if (!defender2.isAlive()) team1.poll();
            System.out.println(attacker2.name +" deals " + defender2.name +" " + attacker2.attack + " damage");


            System.out.println("Team 1: " + team1);
            System.out.println("Team 2: " + team2);
            System.out.println("-----------------------------------");
        }

        //kdo vyhral? 
        if (team1.isEmpty()) {
            System.out.println("Team 2 wins the battle!");
        } else System.out.println("team 1 wins the battle");
    }
}
