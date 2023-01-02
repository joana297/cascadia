package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Enum.ModeEnum;
import com.cascadia.game.Views.GameScreen;

public class RuleCardsStage {
    Cascadia cascadia;
    GameScreen gameScreen;
    public Stage stage =new Stage(new ScreenViewport());
    public RuleCardsStage(Cascadia cascadia, GameScreen gameScreen)
    {
        this.cascadia = cascadia;
        this.gameScreen = gameScreen;
        createRuleCard(cascadia.mode);
    }
    public void createRuleCard(ModeEnum mode) {

        int width = 100;
        int height = (gameScreen.boardHeight) / 4;
        Image bear = setModeCard(width, height, "BEAR", mode,stage);
        Image deer = setModeCard(width, height, "DEER", mode,stage);
        Image fox = setModeCard(width, height, "FOX", mode,stage);
        Image buzzard = setModeCard(width, height, "BUZZARD", mode,stage);
        Image salmon = setModeCard(width, height, "SALMON", mode,stage);

        bear.setPosition(0, 0);
        deer.setPosition(0, height + 5);
        fox.setPosition(0, (height * 2) + 10);
        buzzard.setPosition(0, height * 3 + 15);
        salmon.setPosition(0, height * 4 + 20);
        stage.getRoot().setPosition(gameScreen.boardX + gameScreen.boardWidth + 20, gameScreen.menuStage.stage.getRoot().getY() - gameScreen.menuStage.stage.getHeight() + 200);


    }
    public Image setModeCard(int width, int height, String name, ModeEnum mode, Stage stage) {
        Image img = new Image(new Texture("Animal/"+name+"/mode"+mode+"/RuleCardSmall.jpeg"));
        img.setSize(width, height);
        stage.addActor(img);
        return img;
    }
}
