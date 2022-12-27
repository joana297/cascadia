package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.HexagonalTiledMapRenderer;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameScreen;

public class PlayersBoardsStage {
    Cascadia cascadia;
    GameScreen gameScreen;

    public OrthographicCamera camera;
    public HexagonalTiledMapRenderer tmr;
    public TiledMap mapTest;

    int playerBoardWidth,playerBoardHeight;
    public PlayersBoardsStage(Cascadia cascadia, GameScreen gameScreen)
    {
        this.cascadia=cascadia;
        this.gameScreen=gameScreen;
        playerBoardWidth = (gameScreen.boardWidth - 20 / 3);
        playerBoardHeight = 5000;
        getMap();

    }

    void getMap()
    {
         playerBoardWidth=((playerBoardWidth*4 )*3)+20*4;

        camera = new OrthographicCamera();
        //I Unit (Viewport) =4Pixel
        System.out.println(gameScreen.boardY);
        camera.setToOrtho(false, playerBoardWidth ,  playerBoardHeight);
        camera.position.set(gameScreen.boardX+(gameScreen.boardWidth*4)-playerBoardWidth/8,gameScreen.boardY +(gameScreen.boardHeight*4)+playerBoardHeight/8,0);
        camera.update();

        mapTest=new TmxMapLoader().load("CascadiaMap.tmx");
        tmr=new HexagonalTiledMapRenderer(mapTest);
        tmr.setView(camera);

    }
}
