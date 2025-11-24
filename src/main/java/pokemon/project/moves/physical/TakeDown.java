package pokemon.project.moves.physical;
import ru.ifmo.se.pokemon.*;

public class TakeDown extends PhysicalMove {
    public TakeDown() {
        super(Type.NORMAL, 90, 85);
    }

    @Override
    protected void applySelfDamage(Pokemon att, double damage) {
        int recoilDamage = (int) Math.round(damage / 4.0);
        att.setMod(Stat.HP, -recoilDamage);
    }

    @Override
    protected String describe() {
        return "несется в атаку Take Down и получает урон от отдачи";
    }
}