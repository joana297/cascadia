package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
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
    public void createRuleCard(char modus) {

        int width = 100;
        int height = (gameScreen.mainBoardHeight) / 4;
        Image bear = setModusCard(width, height, "Bear", modus,stage);
        Image elk = setModusCard(width, height, "Elk", modus,stage);
        Image fox = setModusCard(width, height, "Fox", modus,stage);
        Image hawk = setModusCard(width, height, "Hawk", modus,stage);
        Image salmon = setModusCard(width, height, "Salmon", modus,stage);

        bear.setPosition(0, 0);
        elk.setPosition(0, height + 5);
        fox.setPosition(0, (height * 2) + 10);
        hawk.setPosition(0, height * 3 + 15);
        salmon.setPosition(0, height * 4 + 20);
        stage.getRoot().setPosition(gameScreen.mainBoardX + gameScreen.mainBoardWidth + 20, gameScreen.menuStage.stage.getRoot().getY() - gameScreen.menuStage.stage.getHeight() + 200);


    }
    public Image setModusCard(int width, int height, String name, Character mode,Stage stage) {
        Image img = new Image(new Texture("Animals/"+name+"/mode"+mode+"/RuleCardSmall.jpeg"));
        img.setSize(width, height);
        stage.addActor(img);
        return img;
    }
}
