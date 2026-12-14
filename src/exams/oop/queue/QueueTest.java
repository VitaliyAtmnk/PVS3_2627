package exams.oop.queue;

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

        Queue<Employee> employees = new LinkedList<>();
        Queue<Task> tasks = new LinkedList<>();

        ArrayList<Employee> checkOut = new ArrayList<>();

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

        while (!employees.isEmpty()) {

            Employee firstEmployee = employees.poll();

            while (!tasks.isEmpty()) {

                Task firstTask = tasks.poll();

                if (firstEmployee.canWork(firstTask)) {

                    firstEmployee.totalReward += REWARD_Value;
                    firstEmployee.tasksCompleted++;
                    firstEmployee.freeTime -= firstTask.completeTime;

                    System.out.println(firstEmployee.name + " completed task " + firstTask.taskName);
                }

                else break;
            }

            System.out.println(firstEmployee.name + " is done for the day...");
            checkOut.add(firstEmployee);
        }

        System.out.println();

        for (Employee employee : checkOut) {

            System.out.println("Employee " + employee.name + " made " + employee.totalReward + " from " + employee.tasksCompleted);
        }
    }
}
class Employee{
    String name;
    int freeTime;
    int reward;
    int tasksDone;

    static class Employee {

        private String name;
        private int freeTime;
        private int tasksCompleted;
        private int totalReward;

        public Employee(String name, int freeTime) {

            this.name = name;
            this.freeTime = freeTime;
        }

        @Override
        public String toString() {

            return "Employee{" +
                    "name='" + name + '\'' +
                    ", freeTime=" + freeTime +
                    '}';
        }

        public boolean canWork(Task task) {

            if (freeTime >= task.completeTime) {

                return true;
            }

            else return false;
        }
    }

    static class Task {

        private String taskName;
        private int completeTime;

        public Task(String taskName, int completeTime) {

            this.taskName = taskName;
            this.completeTime = completeTime;
        }
    }
}