package Personas;

import pokemon.pokemon;

public class LiderGimnasio extends Persona {

    private String region;
    private String ciudad;
    private boolean sinDerrotar;

    // Constructor completo
    public LiderGimnasio(String nombre, int edad, pokemon pokemonFavorito, int numPokemon,
                         String region, String ciudad, boolean sinDerrotar) {
        super(nombre, edad, pokemonFavorito, numPokemon);
        this.region = region;
        this.ciudad = ciudad;
        this.sinDerrotar = sinDerrotar;
    }

    // Constructor vacío
    public LiderGimnasio() {}

    // Getters y setters
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public boolean getSinDerrotar() { return sinDerrotar; }
    public void setSinDerrotar(boolean sinDerrotar) { this.sinDerrotar = sinDerrotar; }

    @Override
    public String toString() {
        return "LiderGimnasio{" +
                "region='" + region + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", sinDerrotar=" + sinDerrotar +
                '}';
    }
}

