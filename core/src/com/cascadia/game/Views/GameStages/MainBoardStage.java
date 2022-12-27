package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.maps.tiled.TiledMapTileSet;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.HexagonalTiledMapRenderer;
import com.badlogic.gdx.maps.tiled.renderers.OrthoCachedTiledMapRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameScreen;

public class MainBoardStage {
    public Stage stage = new Stage(new ScreenViewport());

    Cascadia cascadia;
    GameScreen gameScreen;



    //TODO
    public OrthographicCamera camera;
    public HexagonalTiledMapRenderer tmr;
    public TiledMap mapTest;

    public MainBoardStage(Cascadia cascadia, GameScreen gameScreen) {
        this.cascadia = cascadia;
        this.gameScreen = gameScreen;
        gameScreen.boardX = (cascadia.CANVAS_WIDTH / 2) - (gameScreen.boardWidth / 2);
        gameScreen.boardY = (cascadia.CANVAS_HEIGHT / 2) - (gameScreen.boardHeight / 2);
        createBoard();

    }

    private void createBoard() {

        camera = new OrthographicCamera();
        //I Unit (Viewport) =4Pixel
        camera.setToOrtho(false,  gameScreen.boardWidth*4 ,  gameScreen.boardHeight*4);
        camera.position.set(gameScreen.boardX+ (gameScreen.boardWidth / 2)-50,gameScreen.boardY + (gameScreen.boardHeight / 2),0);
        camera.update();

        mapTest=new TmxMapLoader().load("CascadiaMap.tmx");
        tmr=new HexagonalTiledMapRenderer(mapTest);

        tmr.setView(camera);




    }

}
