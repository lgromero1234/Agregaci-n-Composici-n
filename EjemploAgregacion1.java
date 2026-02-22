
class Motor {
    private String tipo;
    public Motor(String tipo) {
        this.tipo = tipo;
    }
    public String getTipo() {
        return tipo;
    }
}

class Auto {
    private String marca;
    private Motor motor;
    public Auto(String marca, Motor motor) {
        this.marca = marca;
        this.motor = motor;
    }
    public String getMarca() {
        return marca;
    }
    public Motor getMotor() {
        return motor;
    }
}

public class EjemploAgregacion1 {
    public static void main(String[] args) {
        Motor m = new Motor("Gasolina");
        Auto a = new Auto("Toyota", m);
        System.out.println(a.getMarca());
        System.out.println(a.getMotor().getTipo());
    }
}
