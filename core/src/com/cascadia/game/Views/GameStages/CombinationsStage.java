package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameScreen;

public class CombinationsStage {
    public Stage stage=new Stage(new ScreenViewport());
    Group[] combinationStage=new Group[4];
    Image logo = new Image(new Texture("map.jpg"));
    Cascadia cascadia;
    GameScreen gameScreen;
    int combinationHeight;
    int combinationWidth;
    public CombinationsStage(Cascadia cascadia, GameScreen gameScreen)
    {
        this.cascadia = cascadia;
        this.gameScreen = gameScreen;
        combinationHeight=(gameScreen.boardHeight - 30) / 4;
                combinationWidth = 150;
        logo.setHeight(combinationHeight);
        logo.setWidth(combinationWidth);
            createCominations();
    }
    //TODO fix x and y
    public void createCominations()
    {
        for(int i=0;i<4;i++)
        {
            combinationStage[i]=new Group();
            logo.setPosition(0,0);
            combinationStage[i].addActor(logo);
        }
        int y=0;
        for(int i=0;i<4;i++)
        {
            combinationStage[i].setPosition(0,y);
            stage.addActor(combinationStage[i]);

            y+=50;
        }
        stage.getRoot().setPosition(gameScreen.boardX - logo.getWidth() - 10, gameScreen.boardY);
    }

}
