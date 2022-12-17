package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameScreen;

public class PlayersBoardsStage {
    Cascadia cascadia;
    GameScreen gameScreen;
    public Stage stage=new Stage(new ScreenViewport());
    public PlayersBoardsStage(Cascadia cascadia, GameScreen gameScreen)
    {
        this.cascadia=cascadia;
        this.gameScreen=gameScreen;
        createPlayersBoardStage();
    }
    public void createPlayersBoardStage() {


        int logoWidth = (gameScreen.boardWidth - 20) / 3;
        int logoHeight = 150;
        Image logo = new Image(new Texture("map.jpg"));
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
}
