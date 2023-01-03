package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Controllers.GameLogic.MainGame;
import com.cascadia.game.Views.GameScreen;

public class PlayMenuStage {
    Cascadia cascadia;
    GameScreen gameScreen;
    MainGame mainGame;

    public Stage stage = new Stage(new ScreenViewport());
    TextButton tierAbgebenButton;
    TextButton undoStepButton;
    TextButton zapfenButton;
    TextButton nextPlayerButton;

    public PlayMenuStage(Cascadia cascadia, GameScreen gameScreen) {
        this.cascadia = cascadia;
        this.gameScreen = gameScreen;
        mainGame=gameScreen.mainGame;

        createPlayMenu();

    }

    public void createPlayMenu() {

        stage.getRoot().setSize(100, 100);
        stage.getRoot().setPosition(gameScreen.boardX, gameScreen.boardY + gameScreen.boardHeight + 90);

        tierAbgebenButton = cascadia.createButton("Tier Abgeben", stage);
        tierAbgebenButton.setPosition(0, 0);

        undoStepButton = cascadia.createButton("Undo Step", stage);
        undoStepButton.setPosition(tierAbgebenButton.getWidth() + 10, 0);

        zapfenButton = cascadia.createButton("Zapfen", stage);
        zapfenButton.setPosition(tierAbgebenButton.getWidth() + undoStepButton.getWidth() + 20, 0);

        nextPlayerButton = cascadia.createButton("Next Player", stage);
        nextPlayerButton.setPosition(tierAbgebenButton.getWidth() + undoStepButton.getWidth() + zapfenButton.getWidth() + 30, 0);

        int menuButtonsHeight = (int) tierAbgebenButton.getHeight();

    }

    public void addEvent(int x, int y) {
        int actuallStageY = (int) (stage.getHeight() - stage.getRoot().getY());

        if ((y <= actuallStageY) && (y >= actuallStageY - undoStepButton.getHeight())) {
            if ((x >= stage.getRoot().getX()) && (x <= stage.getRoot().getX() + tierAbgebenButton.getWidth())) {
                System.out.println("u clicked on tier Abgeben");
                mainGame.tierAbgeben();
            }
            if ((x >= stage.getRoot().getX() + tierAbgebenButton.getWidth() + 10) && (x <= stage.getRoot().getX() + tierAbgebenButton.getWidth() + 10 + undoStepButton.getWidth())) {
                System.out.println("u clicked on undo step");
                mainGame.undoStep();
            }
            if((x>=stage.getRoot().getX()+ tierAbgebenButton.getWidth()+20+ undoStepButton.getWidth())&&(x<=stage.getRoot().getX()+ tierAbgebenButton.getWidth()+20+ undoStepButton.getWidth()+ zapfenButton.getWidth())) {
                System.out.println("u clicked on zapfen");
                mainGame.zapfen();
                gameScreen.combinationsStage.update();

            }
            if((x>=stage.getRoot().getX()+ tierAbgebenButton.getWidth()+30+ undoStepButton.getWidth()+ zapfenButton.getWidth())&&(x<=stage.getRoot().getX()+ tierAbgebenButton.getWidth()+30+ undoStepButton.getWidth()+ zapfenButton.getWidth()+ nextPlayerButton.getWidth())) {
                System.out.println("u clicked on next player");
                mainGame.currentPlayer.isMain=false;
                mainGame.nextPlayer();
            }
        }


    }
}
