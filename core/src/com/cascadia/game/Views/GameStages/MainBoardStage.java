package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.*;
import com.badlogic.gdx.maps.tiled.renderers.HexagonalTiledMapRenderer;
import com.badlogic.gdx.maps.tiled.renderers.OrthoCachedTiledMapRenderer;
import com.badlogic.gdx.maps.tiled.tiles.StaticTiledMapTile;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Cell;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.GameViewClassesRelated.Player;
import com.cascadia.game.GameViewClassesRelated.WildCard;
import com.cascadia.game.Views.GameScreen;

public class MainBoardStage {
    public Stage stage = new Stage(new ScreenViewport());

    Cascadia cascadia;
    GameScreen gameScreen;


    //TODO
    public OrthographicCamera camera;
    public HexagonalTiledMapRenderer tmr;
    public TiledMap map;
    int width, height, x, y;
    public Player mainPlayer;

    public MainBoardStage(Cascadia cascadia, GameScreen gameScreen) {
        this.cascadia = cascadia;
        this.gameScreen = gameScreen;
        gameScreen.boardX = (cascadia.CANVAS_WIDTH / 2) - (gameScreen.boardWidth / 2);
        gameScreen.boardY = (cascadia.CANVAS_HEIGHT / 2) - (gameScreen.boardHeight / 2);
        width = gameScreen.boardWidth * 4;
        height = gameScreen.boardHeight * 4;
        x = gameScreen.boardX + (gameScreen.boardWidth / 2) - 50;
        y = gameScreen.boardY + (gameScreen.boardHeight / 2);

       createMainBoard();

    }

    public void createMainBoard() {

        mainPlayer = getMainPlayer();
        mainPlayer.board=mainPlayer.getMap(x,y,width,height);

    }

    Player getMainPlayer() {
        for (int i = 0; i < cascadia.players.length; i++) {
            if (cascadia.players[i].isMain)
                return cascadia.players[i];
        }
        return null;
    }

    private void setTile() {

//        TiledMapTileLayer layer = (TiledMapTileLayer) map.getLayers().get(0);
//        TiledMapTileLayer.Cell cell = layer.getCell(layer.getWidth() / 2, layer.getHeight() / 2);
//
//        cell.setTile(new StaticTiledMapTile(new TextureRegion(new Texture("WildCard/tile2.png"))));
//
//        System.out.println(layer.getName());
    }

}
