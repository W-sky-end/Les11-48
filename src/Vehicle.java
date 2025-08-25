public class Vehicle {
    private final Moveable moveable;

    public Vehicle(Moveable moveable) {
        this.moveable = moveable;
    }

    public void move(int weight) {
        moveable.move();
        boolean ok = moveable.forceN() >= weight;
        System.out.println(ok ? "Vehicle move" : "Vehicle not move");
    }

    public void refuel(int litters) {
        if (moveable instanceof Refuelable refuelable) {
            refuelable.refuel(litters);
        } else {
            System.out.println("This cannot be refuel");

        }
    }
}
