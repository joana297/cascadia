package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Controllers.SaveAGame;
import com.cascadia.game.Views.GameScreen;
import com.cascadia.game.Views.IntroScreen;
import com.cascadia.game.Views.MainMenuScreens.SettingsScreen;
import com.cascadia.game.Views.ScoringScreen;

public class MenuStage {
    Cascadia cascadia;
    GameScreen gameScreen;

    public Stage stage = new Stage(new ScreenViewport());

    TextButton speichernButton;
    TextButton einstellungenButton;
    TextButton beendenButton;

    public MenuStage(Cascadia cascadia, GameScreen gameScreen) {
        this.cascadia = cascadia;
        this.gameScreen = gameScreen;

        stage.getRoot().setPosition(gameScreen.boardX + gameScreen.boardWidth + 20, cascadia.CANVAS_HEIGHT - 150);
        createButtons();

    }

    public void createButtons() {
        speichernButton = cascadia.createButton("Speichern", stage);
        einstellungenButton = cascadia.createButton("Einstellungen", stage);
        beendenButton = cascadia.createButton("Beenden", stage);

        beendenButton.setPosition(0, 0);
        einstellungenButton.setPosition(0, beendenButton.getHeight() + 10);
        speichernButton.setPosition(0, beendenButton.getHeight() + einstellungenButton.getHeight() + 20);
    }

    public void addEvent(int x, int y) {

        int actuallStageY= (int) (stage.getHeight()-stage.getRoot().getY());
        if((x>=stage.getRoot().getX())&&(x<=stage.getRoot().getX()+beendenButton.getWidth()))
        {
           if((y<=actuallStageY)&&(y>=actuallStageY-beendenButton.getHeight()))
               System.out.println("u clicked on beenden");
            cascadia.setScreen(new ScoringScreen(cascadia,gameScreen));
        }
        if((x>=stage.getRoot().getX())&&(x<=stage.getRoot().getX()+einstellungenButton.getWidth()))
        {
            if((y<=actuallStageY-beendenButton.getHeight()-10)&&(y>=actuallStageY-beendenButton.getHeight()-10-einstellungenButton.getHeight()))
                System.out.println("u clicked on einstellung");
            cascadia.setScreen(new SettingsScreen(cascadia,gameScreen));
        }
        if((x>=stage.getRoot().getX())&&(x<=stage.getRoot().getX()+speichernButton.getWidth()))
        {
            if((y<=actuallStageY-beendenButton.getHeight()-20-einstellungenButton.getHeight())&&(y>=actuallStageY-beendenButton.getHeight()-20-einstellungenButton.getHeight()-speichernButton.getHeight()))
                System.out.println("u clicked on speichern");
                //save and go back to intro
                SaveAGame saveAGame=new SaveAGame(cascadia,gameScreen);
            cascadia.setScreen(new IntroScreen(cascadia));


        }

    }
}
