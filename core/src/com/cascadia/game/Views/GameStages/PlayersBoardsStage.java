package com.cascadia.game.Views.GameStages;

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
        playerBoardWidth = (gameScreen.mainBoardWidth - 20 / 3);
        playerBoardWidth = ((playerBoardWidth * 4) * 3) + 20 * 4;
        playerBoardHeight = 5000;
        x = gameScreen.mainBoardX + (gameScreen.mainBoardWidth * 4) - playerBoardWidth / 8;
        y = gameScreen.mainBoardY + (gameScreen.mainBoardHeight * 4) + playerBoardHeight / 8;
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
