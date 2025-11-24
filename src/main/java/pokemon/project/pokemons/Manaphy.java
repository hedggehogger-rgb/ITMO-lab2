package pokemon.project.pokemons;

import pokemon.project.moves.status.*;
import pokemon.project.moves.special.*;
import ru.ifmo.se.pokemon.*;

public final class Manaphy extends Pokemon {
    public Manaphy(String name, int level) {
        super(name, level);

        setStats(100, 100, 100, 100, 100, 100);
        setType(Type.WATER);

        setMove(new Confide(), new AcidArmor(), new Blizzard(), new IceBeam());
    }
}