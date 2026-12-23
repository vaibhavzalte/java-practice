package uv;

public class Main {
    public static void main(String[] args) {
        Bike<DomminarBike> bikes = new Bike<DomminarBike>(new DomminarBike(), new DomminarBike());

        DomminarBike bike1 =bikes.getBike1();
        DomminarBike bike2 =bikes.getBike2();

        bike1.getDomminarBikeName();
        bike2.getDomminarBikeName();
    }
}
