package com.cascadia.game.Views.ScoringStages;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameScreen;

public class ScoringTableStage {
    Cascadia cascadia;
    GameScreen gameScreen;
    public Stage stage;
    public ScoringTableStage(Cascadia cascadia, GameScreen gameScreen)
    {
        this.cascadia=cascadia;
        this.gameScreen=gameScreen;
        stage=new Stage(new ScreenViewport());
        Image scoringTable = new Image(new Texture("./scoringTable.png"));
        //scoringTable.setHeight(gameScreen.boardHeight);
        //stage.getRoot().setPosition(gameScreen.boardX - scoringTable.getWidth() - 10, gameScreen.boardY);
        stage.addActor(scoringTable);
    }
}
