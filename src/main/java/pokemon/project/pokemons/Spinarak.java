package pokemon.project.pokemons;

import pokemon.project.moves.physical.Facade;
import pokemon.project.moves.physical.PoisonJab;
import pokemon.project.moves.special.NightShade;
import ru.ifmo.se.pokemon.*;

public class Spinarak extends Pokemon {
    public Spinarak(String name, int level) {
        super(name, level);

        setStats(40, 60, 40, 40, 40, 30);
        setType(Type.BUG, Type.POISON);

        setMove(new Facade(), new PoisonJab(), new NightShade());
    }
}