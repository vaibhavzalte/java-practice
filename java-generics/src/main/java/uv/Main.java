package uv;

public class Main {
    public static void main(String[] args) {
        Bike bikes = new Bike(new DomminarBike(), new TVS());

        DomminarBike bike1 =(DomminarBike) bikes.getBike1();
        TVS bike2 =(TVS) bikes.getBike2();

        bike1.getDomminarBikeName();
        bike2.getTVSName();
    }
}
