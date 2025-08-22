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
    private final SpriteGroup art = SpriteGallery.chickenFarmer;
    private int x;
    private int y;
    public ChickenFarmer(int x, int y){
        super(x,y);
        setSprite(art.getSprite("down"));
        this.x = x;
        this.y = y;
    }

    @Override
    public int getDamage(){
        return 2;
    }

    public void move(Direction direction, int amount){
        switch (direction){
            case EAST: {setX(getX() + amount); setSprite(art.getSprite("right"));}
            break;
            case WEST: {setX(getX() - amount); setSprite(art.getSprite("down"));}
            break;
            case SOUTH: {setY(getY() + amount); setSprite(art.getSprite("left"));}
            break;
            case NORTH: {setY(getY() - amount); setSprite(art.getSprite("up"));}
        }

    }

    public void tick(EngineState engineState){

    }
}
