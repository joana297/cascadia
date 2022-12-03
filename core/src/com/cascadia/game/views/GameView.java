package com.cascadia.game.views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;

public class GameView {
    final Cascadia cascadia;
    Stage buttonsStage;
    int boardHeight, boardWidth;
    int boardX, boardY;

    GameView(Cascadia cascadia) {
        this.cascadia = cascadia;
        boardHeight = 400;
        boardWidth = 700;
        boardX = (cascadia.CANVAS_WIDTH / 2) - (boardWidth / 2);
        boardY = (cascadia.CANVAS_HEIGHT / 2) - (boardHeight / 2);
        buttonsStage = new Stage(new ScreenViewport());
        buttonsStage.getRoot().setPosition(boardX + boardWidth + 20, cascadia.CANVAS_HEIGHT - 150);
        AddButtons();
    }

    public TextButton addButton(String label, Stage stage) {
        Skin mySkin = new Skin(Gdx.files.internal("skin/flat-earth/skin/flat-earth-ui.json"));
        TextButton bt = new TextButton(label, mySkin);
        stage.addActor(bt);
        return bt;
    }


    public void AddButtons() {
        TextButton speichernButton = addButton("Speichern", buttonsStage);

        TextButton einstellungenButton = addButton("Einstellungen", buttonsStage);

        TextButton beendenButton = addButton("Beenden", buttonsStage);
        beendenButton.setPosition(0, 0);
        einstellungenButton.setPosition(0, beendenButton.getHeight() + 10);
        speichernButton.setPosition(0, beendenButton.getHeight() + einstellungenButton.getHeight() + 20);
    }
}
