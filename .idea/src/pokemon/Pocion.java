package pokemon;

public class Pocion {
    private int puntosRestaurados;
    private double precio;

    // Constructor completo
    public Pocion(int puntosRestaurados, double precio) {
        this.puntosRestaurados = puntosRestaurados;
        this.precio = precio;
    }

    // Constructor vacío
    public Pocion() {
    }

    // Getters y Setters
    public int getPuntosRestaurados() {
        return puntosRestaurados;
    }

    public void setPuntosRestaurados(int puntosRestaurados) {
        this.puntosRestaurados = puntosRestaurados;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }


    // Precio con impuesto
    public double getPrecioConImpuesto(double impuesto) {
        return precio + (precio * impuesto / 100);
    }

    // toString
    @Override
    public String toString() {
        return "Poción: " + precio + " Pokédólares";
    }
}

