
class Corazon {
    public void latir() {
        System.out.println("El corazón está latiendo");
    }
}

class PersonaComp {
    private Corazon corazon;
    public PersonaComp() {
        corazon = new Corazon();
    }
    public Corazon getCorazon() {
        return corazon;
    }
}

public class EjemploComposicion1 {
    public static void main(String[] args) {
        PersonaComp p = new PersonaComp();
        p.getCorazon().latir();
    }
}
