package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameScreen;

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

    }

    public void createPlayMenu() {

        stage.getRoot().setSize(100, 100);
        stage.getRoot().setPosition(gameScreen.mainBoardX, gameScreen.mainBoardY + gameScreen.mainBoardHeight + 90);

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

    public void addEvent(int x, int y) {
        int actuallStageY = (int) (stage.getHeight() - stage.getRoot().getY());

        if ((y <= actuallStageY) && (y >= actuallStageY - undoStep.getHeight())) {
            if ((x >= stage.getRoot().getX()) && (x <= stage.getRoot().getX() + tierAbgeben.getWidth())) {
                System.out.println("u clicked on tier Abgeben");
            }
            if ((x >= stage.getRoot().getX() + tierAbgeben.getWidth() + 10) && (x <= stage.getRoot().getX() + tierAbgeben.getWidth() + 10 + undoStep.getWidth())) {
                System.out.println("u clicked on undo step");
            }
            if((x>=stage.getRoot().getX()+tierAbgeben.getWidth()+20+undoStep.getWidth())&&(x<=stage.getRoot().getX()+tierAbgeben.getWidth()+20+undoStep.getWidth()+zapfen.getWidth())) {
                System.out.println("u clicked on zapfen");
            }
            if((x>=stage.getRoot().getX()+tierAbgeben.getWidth()+30+undoStep.getWidth()+zapfen.getWidth())&&(x<=stage.getRoot().getX()+tierAbgeben.getWidth()+30+undoStep.getWidth()+zapfen.getWidth()+nextPlayer.getWidth())) {
                System.out.println("u clicked on next player");
            }
        }


    }
}
