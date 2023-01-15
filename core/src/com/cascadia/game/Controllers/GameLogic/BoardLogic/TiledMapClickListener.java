package com.cascadia.game.Controllers.GameLogic.BoardLogic;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.cascadia.game.Controllers.GameLogic.Board;
import com.cascadia.game.Controllers.GameLogic.MainGame;

public class TiledMapClickListener extends ClickListener {
    private TiledMapActor actor;
    Board board;

    public TiledMapClickListener(TiledMapActor actor, Board board) {

        this.actor = actor;
        this.board = board;
    }

    @Override
    public void clicked(InputEvent event, float x, float y) {


        Vector3 touchPos = new Vector3();
        touchPos.set(x, y, 0);
       //board.camera.unproject(touchPos);
        int x1 = (int) (touchPos.x / actor.tiledLayer.getTileWidth());
        int y2 = (int) (touchPos.y / actor.tiledLayer.getTileHeight());
        TiledMapTileLayer.Cell cell = actor.tiledLayer.getCell(x1, y2);
        System.out.println(x1 + " " + y2);
        if (cell != null) {
            // The cell at x, y is not null, it has been clicked
            // you can do something with the cell if you want
            cell.getTile().setTextureRegion(new TextureRegion(new Texture("WildCard/tile2.png")));
        }
    }
}
