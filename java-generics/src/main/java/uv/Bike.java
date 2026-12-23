package uv;

public class Bike {
    DomminarBike bike1;
    DomminarBike bike2;

    public Bike(DomminarBike bike1, DomminarBike bike2) {
        this.bike1 = bike1;
        this.bike2 = bike2;
    }

    public DomminarBike getBike1() {
        return bike1;
    }

    public void setBike1(DomminarBike bike1) {
        this.bike1 = bike1;
    }

    public DomminarBike getBike2() {
        return bike2;
    }

    public void setBike2(DomminarBike bike2) {
        this.bike2 = bike2;
    }
}
