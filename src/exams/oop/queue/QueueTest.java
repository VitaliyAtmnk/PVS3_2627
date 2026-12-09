package exams.oop.queue;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class QueueTest {
    public static final int REWARD_Value = 190;

    public static void main(String[] args) {
        /*
        TODO:
         1. Vytvořte třídy
            1.1 Employee
                - atributy Name, freeTime, totalReward
                - konstruktor
                . toString, který vypíše jméno a volný čas
            1.2 Task
                - atributy taskName, completeTime
                - konsturktor

         2. Vytvořte frontu employees a tasks
           - vezměte zaměstnance z fronty a přidělte mu task
           - za každý task dostane fixní odměnu, což je konstanta 
           - pokud task může vypracovat, tak to udělá,
             jinak zaměstnance odebereme s fronty
           - jakmile jsou všechny tasky hotové, nebo zaměstnanci již nemají volný čas
           - směna končí a program vypíše, který zaměstnanec udělal kolik tasku, pokud stihnete, tak i odměnu
           - Pro potřeby úkolu si můžete třídu Employee/Task upravit dle potřeb

           Odevzdání: https://forms.cloud.microsoft/Pages/ResponsePage.aspx?id=f_BDFfkwekCetYp67EGP_1pSNPXTVBFPg7PGychWGEdUREhBSDdMRDlVRkFSTjdBUFROTUpEUjZEWCQlQCNjPTEu

        */
          //připravte proměnné employees & tasks, oboje fronty

        Queue<Employee> employees = new LinkedList<>();
        Queue<Task> tasks = new LinkedList<>();
        List<Employee> finished = new ArrayList<>();

          //odkomentujte následující řádky
        employees.add(new Employee("Jarmil", 600));
        employees.add(new Employee("Boris", 480));
        employees.add(new Employee("Lukas", 360));

        tasks.add(new Task("Exchange cables", 60));
        tasks.add(new Task("Update OS", 45));
        tasks.add(new Task("Install antivirus", 30));
        tasks.add(new Task("Replace hard drive", 120));
        tasks.add(new Task("Clean workstation", 20));
        tasks.add(new Task("Configure network", 90));
        tasks.add(new Task("Test hardware", 50));
        tasks.add(new Task("Set up printer", 25));
        tasks.add(new Task("Troubleshoot Wi-Fi", 35));
        tasks.add(new Task("Backup files", 75));
        tasks.add(new Task("Assemble PC", 150));
        tasks.add(new Task("Optimize performance", 40));
        tasks.add(new Task("Create user accounts", 15));
        tasks.add(new Task("Train new staff", 180));
        tasks.add(new Task("Remove malware", 55));
        tasks.add(new Task("Upgrade RAM", 25));
        tasks.add(new Task("Set up email client", 20));
        tasks.add(new Task("Reset passwords", 10));
        tasks.add(new Task("Patch security vulnerabilities", 80));
        tasks.add(new Task("Calibrate display", 30));

        while (!employees.isEmpty() && !tasks.isEmpty()){
            Employee firstEmployee = employees.poll();
            Task firstTask = tasks.peek();

            if (firstEmployee.canDoTask(firstTask)){
                tasks.poll();

                firstEmployee.freeTime -= firstTask.completeTime;
                firstEmployee.totalReward += REWARD_Value;
                firstEmployee.taskCount++;

                employees.offer(firstEmployee);
            }
            else {
                finished.add(firstEmployee);
            }
        }

        while (!employees.isEmpty()) {
            finished.add(employees.poll());
        }

        for (Employee e : finished){
            System.out.println(e + ", taskCount=" + e.taskCount + ", totalReward=" + e.totalReward);
        }
        System.out.println("Zbývající úkoly: " + tasks.size());
    }
}

class Employee{
    String name;
    int freeTime;
    int totalReward;
    int taskCount;


    public Employee(String name, int freeTime) {
        this.name = name;
        this.freeTime = freeTime;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", freeTime=" + freeTime + "}";
    }

    public boolean canDoTask(Task task){
        return this.freeTime >= task.completeTime;
    }
}

class Task{
    String taskName;
    public int completeTime;

    public Task(String taskName, int completeTime) {
        this.taskName = taskName;
        this.completeTime = completeTime;
    }
}