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


    public Stage stage=new Stage(new ScreenViewport());
    Image logo = new Image(new Texture("map.jpg"));
    int logoWidth,logoHeight;
    public PlayersBoardsStage(Cascadia cascadia, GameScreen gameScreen)
    {
        this.cascadia=cascadia;
        this.gameScreen=gameScreen;
        logoWidth = (gameScreen.boardWidth - 20 / 3);
        logoHeight = 150;
        getMap();
        //createPlayersBoardStage();
    }
    public void createPlayersBoardStage() {




        logo.setHeight(logoHeight);
        logo.setWidth(logoWidth);
        stage.addActor(logo);
        logo.setPosition(0, 0);
        Image logo2 = new Image(new Texture("map.jpg"));
        logo2.setHeight(logoHeight);
        logo2.setWidth(logoWidth);
        stage.addActor(logo2);
        logo2.setPosition(logo.getWidth() + 10, 0);
        Image logo3 = new Image(new Texture("map.jpg"));
        logo3.setHeight(logoHeight);
        logo3.setWidth(logoWidth);
        logo3.setPosition(logo.getWidth() * 2 + 20, 0);
        stage.addActor(logo3);

        stage.getRoot().setSize(logoWidth * 3 + 20, logoHeight);

        int playersStageWidth = logoWidth * 3 + 20;
      int  playersStageHeight = logoHeight;
        stage.getRoot().setPosition(gameScreen.boardX, gameScreen.boardY - logo.getHeight() - 10);


    }
    void getMap()
    {
        int width=((logoWidth*4 )*3)+20*4;
        int height=5000;
        camera = new OrthographicCamera();
        //I Unit (Viewport) =4Pixel
        System.out.println(gameScreen.boardY);
        camera.setToOrtho(false, width ,  height);
        camera.position.set(gameScreen.boardX+(gameScreen.boardWidth*4)-width/8,gameScreen.boardY +(gameScreen.boardHeight*4)+height/8,0);
        camera.update();

        mapTest=new TmxMapLoader().load("CascadiaMap.tmx");
        tmr=new HexagonalTiledMapRenderer(mapTest);
        tmr.setView(camera);

    }
}
