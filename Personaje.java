public class Personaje {
    private String nom;
    private int dinero;

    public Personaje(String nom, int dinero) {
        this.nom = nom;
        this.dinero = dinero;
    }

    
    public void gastarDinero(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor a 0.");
            return;
        }

        if (cantidad > dinero) {
            System.out.println(nom + " no tiene suficiente dinero para gastar " + cantidad + "$.");
        } else {
            dinero -= cantidad;
            System.out.println(nom + " gasta " + cantidad + "$ en ropa nueva.");
        }
    }

    public void mostrarInfo() {
        System.out.println(nom + " tiene " + dinero + "$.");
    }

    public static void main(String[] args) {
        Personaje jugador = new Personaje("Trevor", 500);
        jugador.mostrarInfo();
        jugador.gastarDinero(100); 
        jugador.mostrarInfo();
    }
}
