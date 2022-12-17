package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameScreen;

public class MenuStage {
    Cascadia cascadia;
    GameScreen gameScreen;
    public Stage stage=new Stage(new ScreenViewport());
    public MenuStage(Cascadia cascadia, GameScreen gameScreen)
    {
        this.cascadia=cascadia;
        this.gameScreen=gameScreen;
        stage.getRoot().setPosition(gameScreen.boardX + gameScreen.boardWidth + 20, cascadia.CANVAS_HEIGHT - 150);
        AddButtons();

    }
    public void AddButtons() {
        TextButton speichernButton = cascadia.createButton("Speichern", stage);
        TextButton einstellungenButton = cascadia.createButton("Einstellungen", stage);
        TextButton beendenButton = cascadia.createButton("Beenden", stage);

        beendenButton.setPosition(0, 0);
        einstellungenButton.setPosition(0, beendenButton.getHeight() + 10);
        speichernButton.setPosition(0, beendenButton.getHeight() + einstellungenButton.getHeight() + 20);
    }
}
