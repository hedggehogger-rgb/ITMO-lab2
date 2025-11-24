package pokemon.project.moves.special;
import ru.ifmo.se.pokemon.*;

public class NightShade extends SpecialMove {
    public NightShade() {
        super(Type.GHOST, 0, 100); // Сила 0, т.к. она не используется
    }

    @Override
    protected void applyOppDamage(Pokemon def, double damage) {
        def.setMod(Stat.HP, -50);
    }

    @Override
    protected String describe() {
        return "использует пугающий Night Shade";
    }
}