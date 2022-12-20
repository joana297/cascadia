package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameScreen;
import com.cascadia.game.Views.MainMenuScreens.SettingsScreen;

public class PlayMenuStage {
    Cascadia cascadia;
    GameScreen gameScreen;
    public Stage stage = new Stage(new ScreenViewport());
    TextButton tierAbgeben;
    TextButton undoStep;
    TextButton zapfen;
    TextButton nextPlayer;

    public PlayMenuStage(Cascadia cascadia, GameScreen gameScreen) {
        this.cascadia = cascadia;
        this.gameScreen = gameScreen;
        createPlayMenu();
        addEvent();
    }

    public void createPlayMenu() {

        stage.getRoot().setSize(100, 100);
        stage.getRoot().setPosition(gameScreen.boardX, gameScreen.boardY + gameScreen.boardHeight + 10);

        tierAbgeben = cascadia.createButton("Tier Abgeben", stage);
        tierAbgeben.setPosition(0, 0);

        undoStep = cascadia.createButton("Undo Step", stage);
        undoStep.setPosition(tierAbgeben.getWidth() + 10, 0);

        zapfen = cascadia.createButton("Zapfen", stage);
        zapfen.setPosition(tierAbgeben.getWidth() + undoStep.getWidth() + 20, 0);

        nextPlayer = cascadia.createButton("Next Player", stage);
        nextPlayer.setPosition(tierAbgeben.getWidth() + undoStep.getWidth() + zapfen.getWidth() + 30, 0);

        int menuButtonsHeight = (int) tierAbgeben.getHeight();

    }
//TODO fix event
    public void addEvent() {
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {

                if((y<=stage.getRoot().getY())&&(y>=stage.getRoot().getY()- undoStep.getHeight()))
                {
                    System.out.println("Playmenu");
                }
                //cascadia.setScreen(new SettingsScreen(cascadia));
                return true;
            }
        });
    }
}
