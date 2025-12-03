package Persona;
import pokemon.Pokemon;

public class Persona {
    private String nombre;
    private int edad;
    private pokemon pokemonFavorito;
    private int numPokemon;

    public Persona(String nombre, int edad, pokemon pokemonFavorito, int numPokemon) {
        this.nombre = nombre;
        this.edad = edad;
        this.pokemonFavorito = pokemonFavorito;
        this.numPokemon = numPokemon;
    }

    public Persona() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public pokemon getPokemonFavorito() {
        return pokemonFavorito;
    }

    public void setPokemonFavorito(pokemon pokemonFavorito) {
        this.pokemonFavorito = pokemonFavorito;
    }

    public int getNumPokemon() {
        return numPokemon;
    }

    public void setNumPokemon(int numPokemon) {
        this.numPokemon = numPokemon;
    }

    // Métodos
    public void saludo() {
        System.out.println("Hola, soy " + nombre + " y mi Pokémon favorito es " + pokemonFavorito.getNombre());
    }

    @Override
    public String toString() {
        return nombre + " (" + edad + " años)";
    }
}

