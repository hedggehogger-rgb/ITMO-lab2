package pokemon.project.pokemons;

import pokemon.project.moves.status.Confide;
import pokemon.project.moves.status.FocusEnergy;
import ru.ifmo.se.pokemon.*;

public class PokemonX extends Pokemon {
    public PokemonX(String name, int level) {
        super(name, level);

        setStats(100,30,50,20,70,80);
        setType(Type.DARK, Type.BUG);

        setMove(new FocusEnergy(), new Confide());
    }
}
