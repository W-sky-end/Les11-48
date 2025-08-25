public class Main {
    public static void main(String[] args) {
        Vehicle car = new Vehicle(new Engine(50,25));
        Vehicle moto = new Vehicle(new ElectricEngine(60,20));
        Vehicle oldCar = new Vehicle(new PowerOfHorses(8,2));

        Driver mia = new Driver();
        mia.drive(car,100);
        mia.drive(moto,50);
        mia.drive(oldCar,250);

       car.refuel(10);
    }
}
