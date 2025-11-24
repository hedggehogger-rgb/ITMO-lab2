package pokemon.project.moves.status;
import ru.ifmo.se.pokemon.*;

public class AcidArmor extends StatusMove {
    public AcidArmor() {
        super(Type.POISON, 0, 100);
    }

    @Override
    protected void applySelfEffects(Pokemon p) {
        p.addEffect(new Effect().stat(Stat.DEFENSE, 2));
    }

    @Override
    protected String describe() {
        return "использует Acid Armor и резко повышает свою защиту";
    }
}