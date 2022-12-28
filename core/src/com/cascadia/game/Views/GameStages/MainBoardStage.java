package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.maps.tiled.renderers.HexagonalTiledMapRenderer;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.GameViewClassesRelated.Player;
//import com.cascadia.game.GameViewClassesRelated.WildCard;
import com.cascadia.game.Views.GameScreen;

public class MainBoardStage {
    public Stage stage = new Stage(new ScreenViewport());

    Cascadia cascadia;
    GameScreen gameScreen;


    //TODO
    public OrthographicCamera camera;
    public HexagonalTiledMapRenderer tmr;

    int width, height, x, y;
    public Player mainPlayer;

    public MainBoardStage(Cascadia cascadia, GameScreen gameScreen) {
        this.cascadia = cascadia;
        this.gameScreen = gameScreen;
        gameScreen.mainBoardX = (cascadia.CANVAS_WIDTH / 2) - (gameScreen.mainBoardWidth / 2);
        gameScreen.mainBoardY = (cascadia.CANVAS_HEIGHT / 2) - (gameScreen.mainBoardHeight / 2);
        width = gameScreen.mainBoardWidth * 4;
        height = gameScreen.mainBoardHeight * 4;
        x = gameScreen.mainBoardX + (gameScreen.mainBoardWidth / 2) - 50;
        y = gameScreen.mainBoardY + (gameScreen.mainBoardHeight / 2);

       createMainBoard();
       setTile();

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

//        TiledMapTileLayer layer = (TiledMapTileLayer) mainPlayer.map.getLayers().get(0);
//        TiledMapTileLayer.Cell cell = layer.getCell(0, 0);
//
//        cell.setTile(new StaticTiledMapTile(new TextureRegion(new Texture("WildCard/tile2.png"))));
//
//        System.out.println(layer.getName());
    }

}
