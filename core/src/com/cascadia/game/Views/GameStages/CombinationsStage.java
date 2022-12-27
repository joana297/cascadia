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
     Image wildCard=new Image(new Texture("WildCard/tile.png"));
     Image animalTile=new Image(new Texture("Animals/Bear/tile.png"));
    Image[][] compinationNew=new Image[4][2];


    public CombinationsStage(Cascadia cascadia, GameScreen gameScreen) {
        this.cascadia = cascadia;
        this.gameScreen = gameScreen;

        //heigth responsive to the main board (10 betwwen each combination
        combinationHeight = (gameScreen.boardHeight - 30) / 4;
        combinationWidth = 150;
        stage.getRoot().setPosition(gameScreen.boardX - combinationWidth - 10, gameScreen.boardY);

        createCombinationNew();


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
    public void createCombinationNew()
    {
        int wildCardY=0;
        int animalTileX=70;
        for (int i=0;i<4;i++)
        {
            compinationNew[i][0]=new Image(new Texture("WildCard/tile.png"));
            compinationNew[i][0].setPosition(0,wildCardY);
            stage.addActor(compinationNew[i][0]);


            compinationNew[i][1]=new Image(new Texture("Animals/Bear/tile.png"));
            compinationNew[i][1].setSize(62,62);
            compinationNew[i][1].setPosition(animalTileX,wildCardY);
            stage.addActor(compinationNew[i][1]);
            wildCardY+=combinationHeight+10;
        }
    }

}
