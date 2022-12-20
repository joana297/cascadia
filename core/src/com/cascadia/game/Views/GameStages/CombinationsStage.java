package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameScreen;

public class CombinationsStage {
    Cascadia cascadia;
    GameScreen gameScreen;
    public Stage stage = new Stage(new ScreenViewport());

    Image[] compination = new Image[4];

    int combinationHeight;
    int combinationWidth;


    public CombinationsStage(Cascadia cascadia, GameScreen gameScreen) {
        this.cascadia = cascadia;
        this.gameScreen = gameScreen;

        //heigth responsive to the main board (10 betwwen each combination
        combinationHeight = (gameScreen.boardHeight - 30) / 4;
        combinationWidth = 150;
        stage.getRoot().setPosition(gameScreen.boardX - combinationWidth - 10, gameScreen.boardY);

        createCombination();


    }

    public void createCombination() {
        //didnt  work with group
       int y=0;
        for (int i=0;i<4;i++)
        {
            compination[i]=new Image(new Texture("map.jpg"));
            compination[i].setSize(combinationWidth,combinationHeight);
            compination[i].setPosition(0,y);
            stage.addActor(compination[i]);
            y+=combinationHeight+10;
        }
    }

}
