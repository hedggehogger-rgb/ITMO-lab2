package pokemon.project.moves.physical;
import ru.ifmo.se.pokemon.*;

public class PoisonJab extends PhysicalMove {
    public PoisonJab() {
        super(Type.POISON, 80, 100);
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        if (Math.random() < 0.3) { // Шанс 30%
            Effect.poison(p);
        }
    }

    @Override
    protected String describe() {
        return "наносит удар Poison Jab";
    }
}