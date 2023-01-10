package com.cascadia.game.Controllers.GameLogic.BoardLogic;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.cascadia.game.Controllers.GameLogic.MainGame;

public class TiledMapClickListener extends ClickListener {
    private TiledMapActor actor;

    public TiledMapClickListener(TiledMapActor actor) {
        this.actor = actor;
    }
    @Override
    public void clicked(InputEvent event, float x, float y) {

        System.out.println(x+" " +y);
        System.out.println("event "+event.getTarget());
        System.out.println( actor);
        System.out.println( actor.cell.getTile().getTextureRegion().getU2());

        System.out.println(actor.cell);
        actor.cell.getTile().setTextureRegion(new TextureRegion(new Texture("WildCard/tile2.png")));
       //texture has been reesigned but no update
    }
}
