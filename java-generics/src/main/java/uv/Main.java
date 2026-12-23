package uv;

public class Main {
    public static void main(String[] args) {
        Bike<DomminarBike> dominarbikes = new Bike<DomminarBike>(new DomminarBike(), new DomminarBike());

        DomminarBike bike1 =dominarbikes.getBike1();
        DomminarBike bike2 =dominarbikes.getBike2();

        bike1.getDomminarBikeName();
        bike2.getDomminarBikeName();
        Bike<TVS> tvsbikes = new Bike<TVS>(new TVS(), new TVS());

        TVS tvsbike1 = tvsbikes.getBike1();
        TVS tvsbike2 = tvsbikes.getBike2();

        tvsbike1.getTVSName();
        tvsbike2.getTVSName();

//        Bike<DomminarBike> dominarbikes = new Bike<DomminarBike>(new DomminarBike(), new TVS());
//        it will give compile time error because we are trying to pass TVS object to Bike<DomminarBike> which is not allowed.

    }
}
