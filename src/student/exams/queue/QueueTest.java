package student.exams.queue;


import java.util.ArrayList;
import java.util.LinkedList;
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
*/
        LinkedList aaaaa = new LinkedList<Employee>();
        LinkedList aaa = new LinkedList<Task>();
        Queue<Employee> employees = aaaaa;
        Queue<Task> tasks = aaa;



/*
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

        ArrayList<Employee> fullWorkers = new ArrayList<Employee>();
        Employee work;
        Task task;
        while (!employees.isEmpty() && !tasks.isEmpty()){
            work = employees.poll();
            task = tasks.poll();
            if (task.completeTime < work.freeTime){
                System.out.println(work.Name +" dělá...");
                work.freeTime = work.freeTime - task.completeTime;
                work.totalReward += REWARD_Value;
                work.tasksDone ++;
                employees.offer(work);

            }
            else {
                System.out.println(work.Name + " nemá už čas");
                fullWorkers.add(work);
                tasks.offer(task);
            }

        }


        while (!employees.isEmpty()) {
            fullWorkers.add(employees.poll());
        }


        if (tasks.isEmpty()) {
            System.out.println("práce je hotová");
            for (int i = 0; i < fullWorkers.size(); i++) {
                System.out.println("zaměstnanec " + fullWorkers.get(i).Name + " vypracoval " + fullWorkers.get(i).tasksDone + " úkolů a za to dostal " + fullWorkers.get(i).totalReward + " odměny");
            }
        }

        else {
            System.out.println("práce se nestihla");
            for (int i = 0; i < fullWorkers.size(); i++) {
                System.out.println("zaměstnanec " + fullWorkers.get(i).Name + " vypracoval " + fullWorkers.get(i).tasksDone + " úkolů a za to dostal " + fullWorkers.get(i).totalReward + " odměny");
            }
        }


    }

}