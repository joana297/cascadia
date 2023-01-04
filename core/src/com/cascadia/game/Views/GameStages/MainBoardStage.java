package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.renderers.HexagonalTiledMapRenderer;
import com.badlogic.gdx.maps.tiled.tiles.StaticTiledMapTile;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Controllers.GameLogic.Board;
import com.cascadia.game.Controllers.GameLogic.MainGame;
import com.cascadia.game.Controllers.GameLogic.Player;
//import com.cascadia.game.GameViewClassesRelated.WildCard;
import com.cascadia.game.Views.GameScreen;

public class MainBoardStage {
    public Stage stage = new Stage(new ScreenViewport());

    Cascadia cascadia;
    GameScreen gameScreen;
    MainGame mainGame;
    //TODO
    public OrthographicCamera camera;
    public HexagonalTiledMapRenderer tmr;

    int width, height, x, y;
    public Player mainPlayer;
    public Board mainBoard;

    public Stage boardStage;

    public MainBoardStage(Cascadia cascadia, GameScreen gameScreen) {
        this.cascadia = cascadia;
        this.gameScreen = gameScreen;
        mainGame=gameScreen.mainGame;

        gameScreen.boardX = (cascadia.CANVAS_WIDTH / 2) - (gameScreen.boardWidth / 2);
        gameScreen.boardY = (cascadia.CANVAS_HEIGHT / 2) - (gameScreen.boardHeight / 2);
        width = gameScreen.boardWidth * 4;
        height = gameScreen.boardHeight * 4;
        x = gameScreen.boardX + (gameScreen.boardWidth / 2) - 50;
        y = gameScreen.boardY + (gameScreen.boardHeight / 2);


        mainPlayer=mainGame.currentPlayer;
        mainBoard=mainPlayer.board;
       createMainBoard();

       boardStage=mainBoard.getMap(x,y,width,height);

    }

    public void createMainBoard() {

        mainPlayer=mainGame.currentPlayer;
       mainPlayer.board.boardStage=mainPlayer.board.getMap(x,y,width,height);
        System.out.println("Main Player Name "+mainPlayer.name);
    }
    private void setTile() {
//
      TiledMapTileLayer layer = (TiledMapTileLayer) mainPlayer.board.map.getLayers().get(0);
//
//        TiledMapTileLayer.Cell cell = layer.getCell(layer.getHeight()/2, layer.getWidth()/2);
//
//        System.out.println("X: " +layer.getHeight()/2);
//        cell.setTile(new StaticTiledMapTile(new TextureRegion(new Texture("WildCard/tile2.png"))));
//
//        System.out.println(layer.getName());
    }

}
