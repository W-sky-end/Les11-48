public class PowerOfHorses implements Moveable {
   private final int horse;
   private final  int power;

    public PowerOfHorses(int horse, int power) {
        this.horse = horse;
        this.power = power;
    }

    @Override
    public void move() {
        System.out.println("LOL ill start car with horses");
    }
    @Override

    public int forceN(){
        int value = horse * power;
        return 3 * value;
    }
}
