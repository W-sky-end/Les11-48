public class Engine implements Moveable, Refuelable {
    private int fuelNow;
    private int tank;//это абсолютно не логично что мы перезаряжаем именно двигатель, а не транспорт

    public Engine(int tank, int fuelNow) {
        this.tank = tank;
        this.fuelNow = fuelNow;
    }

    @Override
    public void move() {
        System.out.println("Start car with gas engine");
    }
    @Override
    public int forceN(){
        return 250;
    }
    public void refuel(int liters) {
        if (liters <= 0) {
            System.out.println("Refuel amount must be positive!");
            return;
        }
        int before = fuelNow;
        fuelNow = Math.min(fuelNow + liters, tank);
        int added = fuelNow - before;
        double percent = (fuelNow * 100.0) / tank;
        System.out.printf("Refueled %d l → %d/%d l (%.0f%%)%n", added, fuelNow, tank, percent);
    }

    }

