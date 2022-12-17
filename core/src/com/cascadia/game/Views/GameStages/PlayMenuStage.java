package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameScreen;

public class PlayMenuStage {
    Cascadia cascadia;
    GameScreen gameScreen;
    public Stage stage=new Stage(new ScreenViewport());
    public PlayMenuStage(Cascadia cascadia, GameScreen gameScreen)
    {
        this.cascadia=cascadia;
        this.gameScreen=gameScreen;
        createPlayMenu();
    }
    public void createPlayMenu() {


        stage.getRoot().setSize(100, 100);

        stage.getRoot().setPosition(gameScreen.boardX, gameScreen.boardY + gameScreen.boardHeight + 10);

        Skin mySkin = new Skin(Gdx.files.internal("skin/flat-earth/skin/flat-earth-ui.json"));

        TextButton tierAbgeben = new TextButton("Tier abgeben", mySkin);
        tierAbgeben.setPosition(0, 0);
        TextButton undoStep = new TextButton("Undo Step", mySkin);
        undoStep.setPosition(tierAbgeben.getWidth() + 10, 0);
        TextButton zapfen = new TextButton("Zapfen: 20", mySkin);
        zapfen.setPosition(tierAbgeben.getWidth() * 2 + 20, 0);
        TextButton nextPlayer = new TextButton("Next Player", mySkin);
        nextPlayer.setPosition(tierAbgeben.getWidth() * 3 + 30, 0);
        stage.addActor(tierAbgeben);
        stage.addActor(undoStep);
        stage.addActor(zapfen);
        stage.addActor(nextPlayer);
        int menuButtonsHeight = (int) tierAbgeben.getHeight();

    }
}
