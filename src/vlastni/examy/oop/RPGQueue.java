package vlastni.examy.oop;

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
        opponent.health-=this.attack;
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
            //Smycka souboje
            Character currentTeam1Char = team1.peek();
            Character currentTeam2Char = team2.peek();
            while(currentTeam1Char.isAlive()|| currentTeam2Char.isAlive()){
                currentTeam1Char.attack(currentTeam2Char);
                currentTeam2Char.attack(currentTeam1Char);
                if (!currentTeam1Char.isAlive()) {
                    team1.poll();
                }
                 else if (!currentTeam2Char.isAlive()){
                    team2.poll();
                }
            }
            System.out.println("Team 1: " + team1);
            System.out.println("Team 2: " + team2);
            System.out.println("-----------------------------------");
        }

        //kdo vyhral? 
        if (team1.isEmpty()) {
            System.out.println("Team 2 wins the battle!");
        }
        else {
            System.out.println("Team 1 wins the battle!");
        }
    }
}
