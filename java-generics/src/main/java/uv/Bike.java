package uv;

public class Bike<T> {
    T bike1;
    T bike2;

    public Bike(T bike1, T bike2) {
        this.bike1 = bike1;
        this.bike2 = bike2;
    }

    public T getBike1() {
        return bike1;
    }

    public void setBike1(T bike1) {
        this.bike1 = bike1;
    }

    public T getBike2() {
        return bike2;
    }

    public void setBike2(T bike2) {
        this.bike2 = bike2;
    }
}
