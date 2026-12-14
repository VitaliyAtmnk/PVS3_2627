//package exams.oop.queue;
//
//import java.util.LinkedList;
//import java.util.Queue;
//
//public class QueueTest {
//    public static final int REWARD_Value = 190;
//
//    public static void main(String[] args) {
//        /*
//        TODO:
//         2. Vytvořte frontu employees a tasks
//           - vezměte zaměstnance z fronty a přidělte mu task
//           - za každý task dostane fixní odměnu, což je konstanta
//           - pokud task může vypracovat, tak to udělá,
//             jinak zaměstnance odebereme s fronty
//           - jakmile jsou všechny tasky hotové, nebo zaměstnanci již nemají volný čas
//           - směna končí a program vypíše, který zaměstnanec udělal kolik tasku, pokud stihnete, tak i odměnu
//           - Pro potřeby úkolu si můžete třídu Employee/Task upravit dle potřeb
//
//           Odevzdání: https://forms.cloud.microsoft/Pages/ResponsePage.aspx?id=f_BDFfkwekCetYp67EGP_1pSNPXTVBFPg7PGychWGEdUREhBSDdMRDlVRkFSTjdBUFROTUpEUjZEWCQlQCNjPTEu
//
//        */
//          //připravte proměnné employees & tasks, oboje fronty
//        Queue<Task> tasks = new LinkedList<>();
//        Queue<Employee> employees = new LinkedList<>();
//
//
//        Queue<Employee> employees = new LinkedList<>();
//        Queue<Task> tasks = new LinkedList<>();
//
//        Queue<Employee> finishedEmployees = new LinkedList<>();
//
//          //odkomentujte následující řádky
//        employees.add(new Employee("Jarmil", 600));
//        employees.add(new Employee("Boris", 480));
//        employees.add(new Employee("Lukas", 360));
//
//        tasks.add(new Task("Exchange cables", 60));
//        tasks.add(new Task("Update OS", 45));
//        tasks.add(new Task("Install antivirus", 30));
//        tasks.add(new Task("Replace hard drive", 120));
//        tasks.add(new Task("Clean workstation", 20));
//        tasks.add(new Task("Configure network", 90));
//        tasks.add(new Task("Test hardware", 50));
//        tasks.add(new Task("Set up printer", 25));
//        tasks.add(new Task("Troubleshoot Wi-Fi", 35));
//        tasks.add(new Task("Backup files", 75));
//        tasks.add(new Task("Assemble PC", 150));
//        tasks.add(new Task("Optimize performance", 40));
//        tasks.add(new Task("Create user accounts", 15));
//        tasks.add(new Task("Train new staff", 180));
//        tasks.add(new Task("Remove malware", 55));
//        tasks.add(new Task("Upgrade RAM", 25));
//        tasks.add(new Task("Set up email client", 20));
//        tasks.add(new Task("Reset passwords", 10));
//        tasks.add(new Task("Patch security vulnerabilities", 80));
//        tasks.add(new Task("Calibrate display", 30));
//
//        while(!tasks.isEmpty()) {
//            while(!employees.isEmpty()) {
//                Employee currentEmployee = employees.poll();
//                Task currentTask = tasks.poll();
//                Employee employee;
//
//                if(currentEmployee.getFreeTime() > currentTask.getCompleteTime()) {
//                    currentEmployee.setTotalReward(currentEmployee.getTotalReward() + REWARD_Value);
//                    currentEmployee.setNumOfTasks(currentEmployee.getNumOfTasks() + 1);
//                    System.out.println(currentEmployee.getName() + " is doing " + currentTask.getTaskName());
//                    tasks.poll();
//                }
//                else {
//                    finishedEmployees.offer(employees.poll());
//                    employees.poll();
//                }
//            }
//        }
//        while(!finishedEmployees.isEmpty()) {
//            System.out.println(finishedEmployees.peek().getName() + "done " + finishedEmployees.peek().getNumOfTasks() + " tasks");
//        }
//    }
//}
//
//class Employee {
//    private String Name;
//    private int freeTime;
//    private int totalReward;
//    private int numOfTasks;
//
//    public Employee(String name, int freeTime) {
//        Name = name;
//        this.freeTime = freeTime;
//        totalReward = 0;
//        numOfTasks = 0;
//    }
//
//    @Override
//    public String toString() {
//        return "Employee{" +
//                "Name='" + Name + '\'' +
//                ", freeTime=" + freeTime +
//                '}';
//    }
//
//    public int getNumOfTasks() {
//        return numOfTasks;
//    }
//
//    public void setNumOfTasks(int numOfTasks) {
//        this.numOfTasks = numOfTasks;
//    }
//
//    public String getName() {
//        return Name;
//    }
//
//    public void setName(String name) {
//        Name = name;
//    }
//
//    public int getFreeTime() {
//        return freeTime;
//    }
//
//    public void setFreeTime(int freeTime) {
//        this.freeTime = freeTime;
//    }
//
//    public int getTotalReward() {
//        return totalReward;
//    }
//
//    public void setTotalReward(int totalReward) {
//        this.totalReward = totalReward;
//    }
//}
//
//class Task {
//    private String taskName;
//    private int completeTime;
//
//    public Task(String taskName, int completeTime) {
//        this.taskName = taskName;
//        this.completeTime = completeTime;
//    }
//}
//class Employee{
//    String name;
//    int freeTime;
//    int reward;
//    int tasksDone;
//
//    public String getTaskName() {
//        return taskName;
//    }
//
//    public void setTaskName(String taskName) {
//        this.taskName = taskName;
//    }
//
//    public int getCompleteTime() {
//        return completeTime;
//    }
//
//    public void setCompleteTime(int completeTime) {
//        this.completeTime = completeTime;
//    }
//}