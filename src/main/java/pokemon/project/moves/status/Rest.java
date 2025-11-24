package pokemon.project.moves.status;
import ru.ifmo.se.pokemon.*;

public class Rest extends StatusMove {
    public Rest() {
        super(Type.PSYCHIC, 0, 100);
    }

    protected void applySelfEffects(Pokemon p) {
        Effect e = new Effect().condition(Status.SLEEP).turns(2);
        p.setCondition(e);
        p.setMod(Stat.HP, (int) (p.getStat(Stat.HP) - p.getHP()));
    }

    @Override
    protected String describe() {
        return "использует Rest, засыпает и восстанавливает все здоровье";
    }
}