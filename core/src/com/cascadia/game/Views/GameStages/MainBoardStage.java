package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameScreen;

public class MainBoardStage {
    public Stage stage = new Stage(new ScreenViewport());

    Cascadia cascadia;
    GameScreen gameScreen;

    public MainBoardStage(Cascadia cascadia, GameScreen gameScreen) {
        this.cascadia = cascadia;
        this.gameScreen = gameScreen;
        createBoard();

    }

    private void createBoard() {
        Image map = new Image(new Texture("map.jpg"));
        gameScreen.boardHeight = 400;
        gameScreen.boardWidth = 700;
        gameScreen.boardX = (cascadia.CANVAS_WIDTH / 2) - (gameScreen.boardWidth / 2);
        gameScreen.boardY = (cascadia.CANVAS_HEIGHT / 2) - (gameScreen.boardHeight / 2);
        map.setSize(gameScreen.boardWidth, gameScreen.boardHeight);
        map.setPosition(0, 0);
        stage.getRoot().setPosition(gameScreen.boardX, gameScreen.boardY);
        stage.getRoot().setSize(gameScreen.boardWidth,gameScreen.boardHeight);
        stage.addActor(map);
    }
}
