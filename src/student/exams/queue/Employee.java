package student.exams.queue;

public class Employee {
    String Name;
    int freeTime;
    int totalReward;
    int tasksDone;

    public Employee(String name, int freeTime) {
        Name = name;
        this.freeTime = freeTime;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "Name='" + Name + '\'' +
                ", freeTime=" + freeTime +
                '}';
    }
}
