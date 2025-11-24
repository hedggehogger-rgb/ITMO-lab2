package pokemon.project.moves.status;
import ru.ifmo.se.pokemon.*;

public class FocusEnergy extends StatusMove {
    public FocusEnergy() {
        super(Type.NORMAL, 0, 100);
    }

    @Override
    protected void applySelfEffects(Pokemon p) {
        Effect e = new Effect().turns(-1).stat(Stat.ACCURACY, 0); // turns(-1) - постоянный эффект
        p.addEffect(e);
    }

    @Override
    protected String describe() {
        return "использует Focus Energy и концентрируется";
    }
}