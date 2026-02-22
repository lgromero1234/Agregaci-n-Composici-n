
class Profesor {
    private String nombre;
    public Profesor(String nombre) {
        this.nombre = nombre;
    }
    public String getNombre() {
        return nombre;
    }
}

class Universidad {
    private String nombre;
    private Profesor profesor;
    public Universidad(String nombre, Profesor profesor) {
        this.nombre = nombre;
        this.profesor = profesor;
    }
    public String getNombre() {
        return nombre;
    }
    public Profesor getProfesor() {
        return profesor;
    }
}

public class EjemploAgregacion2 {
    public static void main(String[] args) {
        Profesor p = new Profesor("Carlos");
        Universidad u = new Universidad("UNAL", p);
        System.out.println(u.getNombre());
        System.out.println(u.getProfesor().getNombre());
    }
}
