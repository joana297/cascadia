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
    Cascadia cascadia;
    GameScreen gameScreen;
    public Stage stage = new Stage(new ScreenViewport());

    //TODO
    public OrthographicCamera camera;

    public HexagonalTiledMapRenderer tmr;

    int mainBoardwidth, mainBoardheight, mainBoardX, mainBoardY;
    public Player mainPlayer;

    public MainBoardStage(Cascadia cascadia, GameScreen gameScreen) {
        this.cascadia = cascadia;
        this.gameScreen = gameScreen;

        //convert pixel to Vieport Unit
        //1px = 4 Unit
        this.mainBoardwidth = gameScreen.mainBoardWidth * 4;
        this.mainBoardheight = gameScreen.mainBoardHeight * 4;

        //Initialize mainBoard position
        gameScreen.mainBoardX = (cascadia.CANVAS_WIDTH / 2) - (gameScreen.mainBoardWidth / 2);
        gameScreen.mainBoardY = (cascadia.CANVAS_HEIGHT / 2) - (gameScreen.mainBoardHeight / 2);
        //because of the convertion from pixel to Viewport unit we have to reinitialize the mainBoard position
        this.mainBoardX = gameScreen.mainBoardX + (gameScreen.mainBoardWidth / 2) - 50;
        this.mainBoardY = gameScreen.mainBoardY + (gameScreen.mainBoardHeight / 2);
        mainPlayer = getMainPlayer();
        createMainBoard();
        //TODO
        setTile();

    }

    public void createMainBoard() {
        mainPlayer.board = mainPlayer.getMap(mainBoardX, mainBoardY, mainBoardwidth, mainBoardheight);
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
