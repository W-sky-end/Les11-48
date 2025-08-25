public class ElectricEngine implements Moveable, Refuelable {
    private int tank;
    private int fuelNow;

    public ElectricEngine(int tank, int fuelNow) {
        this.tank = tank;
        this.fuelNow = fuelNow;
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
    @Override
    public void move() {
        System.out.println("Start car with electric engine");
    }
    @Override
    public int forceN(){
        return 200;
    }
}
