package personas;

import pokemon.pokemon;

public class Entrenador extends Persona {

    private int medallas;
    private Clase clase;

    // Constructor completo
    public Entrenador(String nombre, int edad, Pokemon pokemonFavorito, int numPokemon, int medallas, Clase clase) {
        super(nombre, edad, pokemonFavorito, numPokemon);
        this.medallas = medallas;
        this.clase = clase;
    }

    // Constructor vacío
    public Entrenador() {}

    // Constructor con medallas a 0
    public Entrenador(String nombre, int edad, Pokemon pokemonFavorito, int numPokemon, Clase clase) {
        super(nombre, edad, pokemonFavorito, numPokemon);
        this.medallas = 0;
        this.clase = clase;
    }

    // Getters y setters
    public int getMedallas() { return medallas; }
    public void setMedallas(int medallas) { this.medallas = medallas; }

    public clase getClase() { return clase; }
    public void setClase(clase Clase) { this.clase = clase; }

    // Métodos
    public void ganarMedallas(int numMedallas) {
        if (numMedallas > 0) {
            medallas += numMedallas;
        }
    }

    public boolean ligaDisponible() {
        if (medallas >= 8) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        return "Entrenador{" +
                "medallas=" + medallas +
                ", clase=" + clase +
                '}';
    }
}

