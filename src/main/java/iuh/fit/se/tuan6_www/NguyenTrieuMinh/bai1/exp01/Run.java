package iuh.fit.se.tuan6_www.NguyenTrieuMinh.bai1.exp01;

public class Run {
    public static void main(String[] args) {
        ICEngine engine = new ICEngine();
        Car car = new Car(engine);
        car.start();
    }
}
