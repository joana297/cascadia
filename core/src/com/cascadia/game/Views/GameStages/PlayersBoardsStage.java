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

    int playerBoardWidth, playerBoardHeight;
    int x, y;

    public PlayersBoardsStage(Cascadia cascadia, GameScreen gameScreen) {
        this.cascadia = cascadia;
        this.gameScreen = gameScreen;

        //I Unit (Viewport) =4Pixel
        playerBoardWidth = (gameScreen.boardWidth - 20 / 3);
        playerBoardWidth = ((playerBoardWidth * 4) * 3) + 20 * 4;
        playerBoardHeight = 5000;
        x = gameScreen.boardX + (gameScreen.boardWidth * 4) - playerBoardWidth / 8;
        y = gameScreen.boardY + (gameScreen.boardHeight * 4) + playerBoardHeight / 8;
        setPlayersBoard();

    }

    void setPlayersBoard() {
        for (int i = 0; i < cascadia.players.length ; i++) {
            if(!cascadia.players[i].isMain) {
                cascadia.players[i].board = cascadia.players[i].getMap(x, y, playerBoardWidth, playerBoardHeight);
                // playersBoard[i]=getMap();
                x -= playerBoardWidth / 6;
            }
        }
    }


}
