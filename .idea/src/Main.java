import Pokemon.Pokemon;
import Pokemon.Pocion;
import Pokemon.Tipo;
import Persona.entrenador;
import Persona.LiderGimnasio;
import Persona.Clase;

public class Main {
    public static void main(String[] args) {
        // Se imprime el toString de los 4 pokemons
        System.out.println(" CREANDO POKÉMON ");
        Pokemon pikachu = new Pokemon("Pikachu", 25, 100, 30);
        Pokemon charmander = new Pokemon("Charmander", 15, 80, 25);
        Pokemon squirtle = new Pokemon("Squirtle", 18, 90, 20);
        Pokemon bulbasaur = new Pokemon("Bulbasaur", 20, 85, 22);

        System.out.println(pikachu);
        System.out.println(charmander);
        System.out.println(squirtle);
        System.out.println(bulbasaur);

        // 2. Ejecutar 2 ataques e imprimir los puntos de salud que le quedan
        System.out.println(" ATAQUES ");
        System.out.println("Puntos de salud de Charmander antes del ataque: " +
                charmander.getPuntosSalud());
        pikachu.atacar(squirtle);
        System.out.println("Pikachu ataca a squirtle");
        System.out.println("Puntos de salud de squirtle después del ataque: " +
                charmander.getPuntosSalud());

        System.out.println("Puntos de salud de Squirtle antes del ataque: " +
                squirtle.getPuntosSalud());
        bulbasaur.atacar(squirtle);
        System.out.println("Bulbasaur ataca a Squirtle!");
        System.out.println("Puntos de salud de Squirtle después del ataque: " +
                squirtle.getPuntosSalud());

        // 3. Crear 1 poción, curar a un Pokémon atacado e imprimir puntos de salud totales
        System.out.println("\n=== CURACIONES ===");
        Pocion pocion = new pocion(20, 150.0);
        System.out.println(pocion);
        System.out.println("Puntos de salud de Charmander antes de curar: " +
                charmander.getPuntosSalud());
        System.out.println("Se usa una poción en Charmander!");
        System.out.println("Puntos de salud de Charmander después de curar: " +
                charmander.getPuntosSalud());

        // 4. Crear 2 entrenadores e imprimir sus toString
        System.out.println(" ENTRENADORES ");
        // 5. Crear 1 líder de gimnasio e imprimir su toString
        System.out.println("LÍDER DE GIMNASIO");
        LiderGimnasio misty = new LiderGimnasio("Misty", 12, squirtle, 8,
                "Kanto", "Ciudad Celeste", true);
        System.out.println(misty);
    }
}

