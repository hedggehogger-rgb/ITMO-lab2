package pokemon.project.moves.physical;
import ru.ifmo.se.pokemon.*;

public class Facade extends PhysicalMove {

    public Facade() {
        super(Type.NORMAL, 70, 100);
    }

    @Override
    protected double calcBaseDamage(Pokemon att, Pokemon def) {
        Status cond = att.getCondition();

        boolean isBoosted = (cond == Status.BURN || cond == Status.POISON || cond == Status.PARALYZE);

        if (isBoosted) {
            System.out.println("Facade's power is doubled!");
            return super.calcBaseDamage(att, def) * 2;
        } else {
            return super.calcBaseDamage(att, def);
        }
    }

    @Override
    protected String describe() {
        return "использует Facade";
    }
}