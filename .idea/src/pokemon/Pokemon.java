package pokemon;

public class Pokemon {

    public String nombre;
    public int nivel;
    public int puntosSalud;
    public int ataque;
    public tipo tipo;

    public Pokemon(String nombre, int nivel, int puntosSalud, int ataque, tipo tipo) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.puntosSalud = puntosSalud;
        this.ataque = ataque;
        this.tipo = tipo;
    }

    public Pokemon() {}

    public Pokemon(String nombre, int nivel, int puntosSalud, int ataque) {
        this(nombre, nivel, puntosSalud, ataque, tipo.NORMAL);
    }

    public boolean debilitado() {
        return puntosSalud <= 0;
    }

    public void atacar(Pokemon p) {
        p.puntosSalud -= this.ataque;
    }

    public String toString() {
        return nombre + " (nivel " + nivel + ")";
    }
}

