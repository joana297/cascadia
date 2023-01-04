package com.cascadia.game.Views.GameStages;

import com.cascadia.game.Cascadia;
import com.cascadia.game.Controllers.GameLogic.MainGame;
import com.cascadia.game.Controllers.GameLogic.Player;
import com.cascadia.game.Views.GameScreen;

public class PlayersBoardsStage {
    Cascadia cascadia;
    GameScreen gameScreen;
    MainGame mainGame;
    Player[] nextPlayers;


    int playerBoardWidth, playerBoardHeight;
    int x, y;

    public PlayersBoardsStage(Cascadia cascadia, GameScreen gameScreen) {
        this.cascadia = cascadia;
        this.gameScreen = gameScreen;
        mainGame = gameScreen.mainGame;

        //I Unit (Viewport) =4Pixel
        playerBoardWidth = (gameScreen.boardWidth - 20 / 3);
        playerBoardWidth = ((playerBoardWidth * 4) * 3) + 20 * 4;
        playerBoardHeight = 5000;
        x = gameScreen.boardX + (gameScreen.boardWidth * 4) - playerBoardWidth / 8;
        y = gameScreen.boardY + (gameScreen.boardHeight * 4) + playerBoardHeight / 8;
        // nextPlayers=new Player[3];

        setPlayersBoard();

    }

    public void setPlayersBoard() {
        x = gameScreen.boardX + (gameScreen.boardWidth * 4) - playerBoardWidth / 8;
        System.out.println("NextPlayers Name");
        for (Player player : mainGame.players) {
            if (!player.isMain) {
                player.board.boardStage = player.board.getMap(x, y, playerBoardWidth, playerBoardHeight);
                x -= playerBoardWidth / 6;
                System.out.println(player.name);
            }
        }
    }
}



