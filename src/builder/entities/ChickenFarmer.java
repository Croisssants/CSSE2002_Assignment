package builder.entities;

import builder.ui.SpriteGallery;

import engine.EngineState;
import engine.art.sprites.Sprite;
import engine.art.sprites.SpriteGroup;
import engine.game.Direction;
import engine.game.Entity;
import engine.timing.*;

import java.util.Random;

public class ChickenFarmer extends Entity implements PlayerInterface.Player {
    private TickTimer timer = new RepeatingTimer(TimerDuration.SHORT);
    private int x;
    private int y;
    public ChickenFarmer(int x, int y){
        super(x,y);
        this.x = x;
        this.y = y;
    }

    @Override
    public int getDamage(){
        return 2;
    }

    public void move(Direction direction, int amount){
        switch (direction){
            case EAST: setX(getX() + 1);
            break;
            case WEST: setX(getX() - 1);
            break;
            case SOUTH: setY(getY() - 1);
            break;
            case NORTH: setY(getY() + 1);
        }

    }

    public void tick(EngineState engineState){
        Animation.tick(engineState);
    }
}
