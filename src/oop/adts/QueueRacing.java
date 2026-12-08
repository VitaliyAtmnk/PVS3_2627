package oop.adts;

import java.util.LinkedList;
import java.util.Queue;

public class QueueRacing {

    private static final int LAP_COUNT = 10;

    public static void main(String[] args) {

        /*
        TODO:

        2. Vytvořte frontu cars obsahující
           všechna závodní vozidla.
           - Na začátku mají všechna vozidla
             plně nabitou baterii.

        3. Simulujte závod na 10 kol.
           - Odeberte první vozidlo z fronty.
           - Pokud má dostatek energie, absolvuje
             jedno kolo a spotřebuje příslušnou
             část energie.
           - Pokud nemá dostatek energie, dobije
             baterii o hodnotu chargingSpeed.
           - Vozidlo nemůže během jednoho tahu
             současně nabíjet a absolvovat kolo.
           - Baterii nelze nabít nad její kapacitu.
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

        cars.add(new ElectricCar("Tesla", 100, 25, 30));
        cars.add(new ElectricCar("Porsche", 120, 35, 45));
        cars.add(new ElectricCar("BMW", 80, 15, 20));
        cars.add(new ElectricCar("Audi", 90, 20, 35));
        cars.add(new ElectricCar("Hyundai", 60, 10, 15));
        cars.add(new ElectricCar("Mercedes", 110, 30, 50));

        while (!cars.isEmpty()) {

            ElectricCar first = cars.poll();

            if (first.canDrive()) {

                first.drive();
            }

            else {

                first.charge();
            }

            if (first.getLapsFinished() >= LAP_COUNT) {

                finishLine.offer(first);
            }

            else {

                cars.offer(first);
            }
        }

        int place = 1;

        while (!finishLine.isEmpty()) {

            System.out.println(place + ". " + finishLine.poll());
            place++;
        }

        System.out.println(ElectricCar.totalBatteryCharge);
    }

    static class ElectricCar {

        private String name;
        private int batteryCapacity;
        private int consumption;
        private int chargingSpeed;
        private int lapsFinished;
        private int timesCharged;

        private final int MAX_BATTERY_CAPACITY;

        public static int totalBatteryCharge;

        public int getMAX_BATTERY_CAPACITY() {

            return MAX_BATTERY_CAPACITY;
        }

        public void setMAX_BATTERY_CAPACITY() {

            if (batteryCapacity > MAX_BATTERY_CAPACITY) {

                this.batteryCapacity = MAX_BATTERY_CAPACITY;
            }

            else if (batteryCapacity <= 0) {

                this.batteryCapacity = 0;
            }

            else {

            }
        }

        public ElectricCar(String name, int batteryCapacity, int consumption, int chargingSpeed) {

            this.name = name;
            this.batteryCapacity = batteryCapacity;
            this.consumption = consumption;
            this.chargingSpeed = chargingSpeed;

            MAX_BATTERY_CAPACITY = batteryCapacity;
            lapsFinished = 0;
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

        public int getLapsFinished() {
            return lapsFinished;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setBatteryCapacity(int batteryCapacity) {
            this.batteryCapacity = batteryCapacity;
        }

        public void setConsumption(int consumption) {
            this.consumption = consumption;
        }

        public void setChargingSpeed(int chargingSpeed) {
            this.chargingSpeed = chargingSpeed;
        }

        public void setLapsFinished(int lapsFinished) {
            this.lapsFinished = lapsFinished;
        }

        public void charge() {

            int remainingLaps = QueueRacing.LAP_COUNT - lapsFinished;

            batteryCapacity = Math.min(remainingLaps * chargingSpeed, MAX_BATTERY_CAPACITY);
            timesCharged++;
            totalBatteryCharge += batteryCapacity;
        }

        public void drive() {

            this.batteryCapacity = Math.max(0, this.batteryCapacity - this.consumption);
            this.lapsFinished++;
        }

        public boolean canDrive() {

            return this.getBatteryCapacity() >= this.getConsumption();
        }
    }
}

class ElectricCar {
    private String name;
    private int batteryCapacity;
    private int consumption;
    private int chargingSpeed;
    private int lapCount;
    private int chargedAmount;

    private final int MAX_BATTERY_CAPACITY;
    public static int totalBatteryCharged;

    public int get_max_capacity() {
        return MAX_BATTERY_CAPACITY;
    }

    public int getLapCount() {
        return lapCount;
    }

    public void setLapCount(int lapCount) {
        this.lapCount = lapCount;
    }

    public int getMAX_BATTERY_CAPACITY() {
        return MAX_BATTERY_CAPACITY;
    }

    public ElectricCar(String name, int batteryCapacity, int consumption, int chargingSpeed) {
        this.name = name;
        this.batteryCapacity = batteryCapacity;
        this.consumption = consumption;
        this.chargingSpeed = chargingSpeed;

        MAX_BATTERY_CAPACITY = batteryCapacity;
        lapCount = 0;
        chargedAmount = 0;
    }

    @Override
    public String toString() {
        return "ElectricCar{" +
                "name='" + name + '\'' +
                ", batteryCapacity=" + batteryCapacity +
                ", consumption=" + consumption +
                ", chargingSpeed=" + chargingSpeed +
                ", chargedAmount=" + chargedAmount +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBatteryCapacity() {
        return batteryCapacity;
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

    public int getConsumption() {
        return consumption;
    }

    public void setConsumption(int consumption) {
        this.consumption = consumption;
    }

    public int getChargingSpeed() {
        return chargingSpeed;
    }

    public void setChargingSpeed(int chargingSpeed) {
        this.chargingSpeed = chargingSpeed;
    }

    public void charge() {
        chargedAmount++;
        int remainingLaps = QueueRacing.LAP_COUNT - lapCount;
        batteryCapacity = Math.min(remainingLaps * chargingSpeed, MAX_BATTERY_CAPACITY);
        totalBatteryCharged += batteryCapacity;
    }

    public void drive() {
        this.batteryCapacity -= this.consumption;
        this.lapCount++;
        /*
        this.setBatteryCapacity(this.getBatteryCapacity() - this.getConsumption());
        this.setLapCount(this.getLapCount() + 1);
        */
    }

    public boolean canDrive() {
        return this.getBatteryCapacity() >= this.getConsumption();
    }
}