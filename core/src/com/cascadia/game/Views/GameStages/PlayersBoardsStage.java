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

    //public OrthographicCamera camera;
    public HexagonalTiledMapRenderer playerBoard1;
    public HexagonalTiledMapRenderer playerBoard2;
    public HexagonalTiledMapRenderer playerBoard3;
    public HexagonalTiledMapRenderer[] playersBoard;
    public TiledMap map;

    int playerBoardWidth, playerBoardHeight;
    int x, y;

    public PlayersBoardsStage(Cascadia cascadia, GameScreen gameScreen) {
        this.cascadia = cascadia;
        this.gameScreen = gameScreen;
        playerBoardWidth = (gameScreen.boardWidth - 20 / 3);
        playerBoardWidth = ((playerBoardWidth * 4) * 3) + 20 * 4;
        playerBoardHeight = 5000;
        x = gameScreen.boardX + (gameScreen.boardWidth * 4) - playerBoardWidth / 8;
        y = gameScreen.boardY + (gameScreen.boardHeight * 4) + playerBoardHeight / 8;
//        playerBoard1=getMap();
//        x -= playerBoardWidth/6 ;
//        playerBoard2=getMap();
//        x -= playerBoardWidth/6 ;
//        playerBoard3=getMap();
        setPlayersBoard();

    }
    void setPlayersBoard()
    {
        playersBoard=new HexagonalTiledMapRenderer[cascadia.players.length-1];
        for(int i=0;i<cascadia.players.length-1;i++)
        {
            playersBoard[i]=getMap();
            x -= playerBoardWidth/6 ;
        }
    }

    HexagonalTiledMapRenderer getMap() {
        OrthographicCamera camera = new OrthographicCamera();
         HexagonalTiledMapRenderer tmr;
        //I Unit (Viewport) =4Pixel
        camera.setToOrtho(false, playerBoardWidth, playerBoardHeight);
        camera.position.set(x, y, 0);
        camera.update();
        map = new TmxMapLoader().load("CascadiaMap.tmx");
        tmr = new HexagonalTiledMapRenderer(map);
        tmr.setView(camera);
        return tmr;
    }
}
