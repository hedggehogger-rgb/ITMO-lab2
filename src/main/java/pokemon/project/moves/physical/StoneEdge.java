package pokemon.project.moves.physical;
import ru.ifmo.se.pokemon.*;

public class StoneEdge extends PhysicalMove {
    public StoneEdge() {
        super(Type.ROCK, 100, 80);
    }

    @Override
    protected double calcCriticalHit(Pokemon att, Pokemon def) {
        if (att.getStat(Stat.SPEED) / 512.0 * 8 > Math.random()) {
            return 2.0;
        }
        return 1.0;
    }

    @Override
    protected String describe() {
        return "атакует острыми камнями Stone Edge";
    }
}