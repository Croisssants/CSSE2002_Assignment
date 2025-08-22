package builder.entities;
import builder.entities.PlayerInterface.Player;
import builder.GameState;
import builder.Tickable;
import builder.ui.RenderableGroup;
import engine.EngineState;
import engine.renderer.Renderable;

import java.util.List;

public class PlayerManager extends Object implements Tickable {
    private final ChickenFarmer farmer;

    public PlayerManager(int x, int y) {
        this.farmer = new ChickenFarmer(x, y);

    }

    public void tick(EngineState state, GameState game) {
        farmer.tick(state);

    }

    public List<Renderable> render(){
        return List.of(farmer);
    }

    public Player getPlayer(){
        return farmer;
    }
}
