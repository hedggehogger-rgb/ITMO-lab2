package pokemon.project.moves.status;
import ru.ifmo.se.pokemon.*;

public class Amnesia extends StatusMove {
    public Amnesia() {
        super(Type.PSYCHIC, 0, 100);
    }

    @Override
    protected void applySelfEffects(Pokemon p) {
        p.addEffect(new Effect().stat(Stat.SPECIAL_DEFENSE, 2));
    }

    @Override
    protected String describe() {
        return "использует Amnesia и резко повышает свою специальную защиту";
    }
}