package com.cascadia.game.Views.ScoringStages;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameScreen;

public class NextPlayerStage {
    Cascadia cascadia;
    GameScreen gameScreen;
    public Stage stage;
    TextButton nextPlayerButton;
    public NextPlayerStage(Cascadia cascadia, GameScreen gameScreen)
    {
        this.cascadia=cascadia;
        this.gameScreen=gameScreen;
        stage=new Stage(new ScreenViewport());
        nextPlayerButton=cascadia.createButton("Next Player",stage);
        stage.getRoot().setPosition(gameScreen.mainBoardX +gameScreen.mainBoardWidth -nextPlayerButton.getWidth(),gameScreen.mainBoardY +gameScreen.mainBoardHeight +90);

    }
}
