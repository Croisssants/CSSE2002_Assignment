package builder.entities;

import builder.GameState;
import builder.Tickable;
import builder.ui.RenderableGroup;
import engine.EngineState;

public class PlayerManager extends Object implements Tickable, RenderableGroup {
    private int x;
    private int y;
    private Tickable Animation;

    public PlayerManager(int x, int y){
        this.x = x;
        this.y = y;

    }

    public void tick(EngineState state, GameState game){
        Animation.tick(state);
    }
}
