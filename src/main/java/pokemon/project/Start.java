package pokemon.project;

import ru.ifmo.se.pokemon.Battle;
import pokemon.project.pokemons.*;

public class Start {

    public static void main(String[] args) {

        Battle b = new Battle();

        Manaphy p1 = new Manaphy("Водолаз", 50);
        Ariados p2 = new Ariados("Паук", 50);
        Mamoswine p3 = new Mamoswine("Большой кабан", 50);
        Spinarak p4 = new Spinarak("Паучок", 50);
        Piloswine p5 = new Piloswine("Кабан", 50);
        Swinub p6 = new Swinub("Поросенок", 50);
        PokemonX p7 = new PokemonX("ПокемонИкс", 50);

        b.addAlly(p1);
        b.addAlly(p2);
        b.addAlly(p3);

        b.addFoe(p4);
        b.addFoe(p5);
        b.addFoe(p6);
        b.addFoe(p7);

        b.go();
    }
}