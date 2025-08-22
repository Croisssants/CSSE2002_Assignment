package builder.entities;
import builder.entities.PlayerInterface.Player;
import builder.GameState;
import builder.Tickable;
import builder.ui.RenderableGroup;
import engine.EngineState;
import engine.game.Direction;
import engine.input.KeyState;
import engine.renderer.Renderable;

import java.util.List;

public class PlayerManager extends Object implements Tickable {
    private final ChickenFarmer farmer;

    public PlayerManager(int x, int y) {
        this.farmer = new ChickenFarmer(x, y);

    }

    public void tick(EngineState state, GameState game) {
        farmer.tick(state);
        KeyState keys = state.getKeys();
        if (keys.isDown('w')){
            farmer.move(Direction.NORTH, 1);
        }
        else if (keys.isDown('s')){
            farmer.move(Direction.SOUTH, 1);
        }
        else if (keys.isDown('a')){
            farmer.move(Direction.WEST, 1);
        }
        else if (keys.isDown('d')){
            farmer.move(Direction.EAST, 1);
        }
    }

    public List<Renderable> render(){
        return List.of(farmer);
    }

    public Player getPlayer(){
        return farmer;
    }
}
