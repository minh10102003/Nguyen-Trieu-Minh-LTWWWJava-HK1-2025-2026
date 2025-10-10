package iuh.fit.se.tuan6_www.NguyenHuynhThaiSon.bai1.exp01;

public class Car {
    private ICEngine engine;

    public Car(ICEngine engine) {
        super();
        this.engine = engine;
    }

    public void start() {
        engine.start();
    }
}
