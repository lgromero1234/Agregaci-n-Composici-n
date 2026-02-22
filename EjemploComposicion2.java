
class Habitacion {
    private String nombre;
    public Habitacion(String nombre) {
        this.nombre = nombre;
    }
    public String getNombre() {
        return nombre;
    }
}

class Casa {
    private Habitacion habitacion;
    public Casa() {
        habitacion = new Habitacion("Sala");
    }
    public Habitacion getHabitacion() {
        return habitacion;
    }
}

public class EjemploComposicion2 {
    public static void main(String[] args) {
        Casa c = new Casa();
        System.out.println(c.getHabitacion().getNombre());
    }
}
