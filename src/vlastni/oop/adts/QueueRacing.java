package vlastni.oop.adts;

import java.util.LinkedList;
import java.util.Queue;

public class QueueRacing {

    static final int LAP_COUNT = 10;

    public static void main(String[] args) {
        /*
        TODO:

        3. Simulujte závod na 10 kol.
           - Odeberte první vozidlo z fronty. DONE
           - Pokud má dostatek energie, absolvuje DONE
             jedno kolo a spotřebuje příslušnou
             část energie.
           - Pokud nemá dostatek energie, dobije
             baterii o hodnotu chargingSpeed.
           - Vozidlo nemůže během jednoho tahu
             současně nabíjet a absolvovat kolo.
           - Vozidlo následně zařaďte na konec fronty.
           - Pokud vozidlo dokončilo všech 10 kol,
             již ho do fronty nevracejte.
           - Závod končí, jakmile všechna vozidla
             dorazí do cíle.

        4. Na konci závodu vypište:
           - výsledné pořadí vozidel,
           - počet nabíjení každého vozidla,
           - celkovou spotřebovanou energii
             každého vozidla,
           - zbývající energii každého vozidla,
           - celkový počet tahů závodu.

        Pro potřeby úkolu si můžete třídu
        ElectricCar upravit dle potřeb.
        */
        Queue<ElectricCar> cars = new LinkedList<>();
        Queue<ElectricCar> finishLine = new LinkedList<>();
        cars.add(new ElectricCar("Porsche", 120, 35, 45));
        cars.add(new ElectricCar("BMW", 80, 15, 20));
        cars.add(new ElectricCar("Audi", 90, 20, 35));
        cars.add(new ElectricCar("Hyundai", 60, 10, 15));
        cars.add(new ElectricCar("Mercedes", 110, 30, 50));
        cars.add(new ElectricCar("Tesla", 100, 25, 30));


        while (!cars.isEmpty()) {
            ElectricCar current = cars.poll();
            if (current.getBatteryCapacity() >= current.getConsumption()) {
                current.drive();
            } else {
                current.charge();
            }
            if (current.getLapCount() >= LAP_COUNT) {
                finishLine.offer(current);
            }
            else {
                cars.offer(current);
            }

        }
        int poradi = 1;
        while(!finishLine.isEmpty()){
            System.out.println(poradi++ + ". " + finishLine.poll());
        }
        System.out.println(ElectricCar.totalBatteryCharge);
    }


}

class ElectricCar {
    private String name;
    private int batteryCapacity;
    private int consumption;
    private int chargingSpeed;
    private final int MAX_BATTERY_CAPACITY;
    private int lapCount;
    private int chargeCount;
    public static int totalBatteryCharge;


    public ElectricCar(String name, int batteryCapacity, int consumption, int chargingSpeed) {
        this.name = name;
        this.batteryCapacity = batteryCapacity;
        this.consumption = consumption;
        this.chargingSpeed = chargingSpeed;

        MAX_BATTERY_CAPACITY = batteryCapacity;
        lapCount = 0;
    }

    @Override
    public String toString() {
        return "ElectricCar{" +
                "name='" + name + '\'' +
                ", batteryCapacity=" + batteryCapacity +
                ", consumption=" + consumption +
                ", chargingSpeed=" + chargingSpeed +
                '}';
    }

    public String getName() {
        return name;
    }

    public int getBatteryCapacity() {
        return batteryCapacity;
    }

    public int getConsumption() {
        return consumption;
    }

    public int getChargingSpeed() {
        return chargingSpeed;
    }

    public int getMaxCapacity() {
        return MAX_BATTERY_CAPACITY;
    }

    public int getLapCount() {
        return lapCount;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBatteryCapacity(int batteryCapacity) {
        if (batteryCapacity > MAX_BATTERY_CAPACITY) {
            this.batteryCapacity = MAX_BATTERY_CAPACITY;
        } else if (batteryCapacity <= 0) {
            this.batteryCapacity = 0;
        } else {
            this.batteryCapacity = batteryCapacity;
        }

    }

    public void setConsumption(int consumption) {
        this.consumption = consumption;
    }

    public void setChargingSpeed(int chargingSpeed) {
        this.chargingSpeed = chargingSpeed;
    }

    public void setLapCount(int lapCount) {
        this.lapCount = lapCount;
    }

    public void charge() {
        int remainingLapse = QueueRacing.LAP_COUNT - lapCount;
        batteryCapacity = Math.min(remainingLapse * chargingSpeed, MAX_BATTERY_CAPACITY);
        chargeCount++;
        totalBatteryCharge += batteryCapacity;
    }

    public void drive() {
        batteryCapacity -= consumption;
        lapCount++;
    }
}
