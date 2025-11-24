package pokemon.project.moves.special;
import ru.ifmo.se.pokemon.*;

public class Blizzard extends SpecialMove {
    public Blizzard() {
        super(Type.ICE, 110, 70);
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        if (Math.random() < 0.1) { // Шанс 10%
            Effect.freeze(p);
        }
    }

    @Override
    protected String describe() {
        return "использует мощный Blizzard";
    }
}