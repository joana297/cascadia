package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.tiles.StaticTiledMapTile;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.GameViewClassesRelated.Combination;
import com.cascadia.game.GameViewClassesRelated.WildcardList;
import com.cascadia.game.Views.GameScreen;


public class CombinationsStage {
    Cascadia cascadia;
    GameScreen gameScreen;
    public Stage stage = new Stage(new ScreenViewport());

    int combinationHeight;
    int combinationWidth;

    Image[][] combinationImage = new Image[4][2];

    Combination combination;


    public CombinationsStage(Cascadia cascadia, GameScreen gameScreen) {
        //TODO
        this.wildcardList = new WildcardList();
        this.bag = new Bag(20);

        this.cascadia = cascadia;
        this.gameScreen = gameScreen;
        this.combination = new Combination(new WildcardList());
        //heigth responsive to the main board (10 betwwen each combination
        combinationHeight = (gameScreen.boardHeight - 30) / 4;

        combinationHeight=62;
        combinationWidth = 62;
        stage.getRoot().setPosition(gameScreen.boardX - combinationWidth*2 - 30, gameScreen.boardY);
        createCombination();

    }


    void createCombination() {
        int wildCardY = 0;
        int animalTileX = 70;
        for (int i = 0; i < 4; i++) {
           //TODO
            Wildcard w = wildcardList.getWildcard();
            compination[i][0] = new Image(w.getImg());
               compination[i][0].setSize(combinationWidth,combinationHeight);
                compination[i][0].setPosition(0, wildCardY);
                stage.addActor(compination[i][0]);

                //TODO
            Animal a = bag.getRandomAnimal();
                compination[i][1] = new Image(a.getImg());
                compination[i][1].setSize(combinationWidth, combinationHeight);
                compination[i][1].setPosition(animalTileX, wildCardY);
                stage.addActor(compination[i][1]);
                wildCardY += combinationHeight + 10;

        }
        System.out.println(wildcardList.getSize());
    }

    public void addEvent(int x, int y) {
        wildCardEvent(x, y);
        animalTileEvent(x, y);
    }

    void wildCardEvent(int x, int y) {

            if((x>=stage.getRoot().getX())&&(x<=stage.getRoot().getX()+ combinationImage[0][0].getWidth()))
            {
                y=y-123;
                int combinationStartY= (int) stage.getRoot().getY();
                int combinationEndY= (int) (stage.getRoot().getY()+combinationHeight);
                for(int i = combinationImage.length-1; i>=0; i--)
                {
                    if((y>=combinationStartY)&&(y<=combinationEndY)) {
                        System.out.println("u clicked on a wild Card number "+i);
                       // compination[i][0].setDrawable(new TextureRegionDrawable(new TextureRegion(new Texture("map.jpg"))));
                       //add wild card to the map

                        TiledMapTileLayer layer = (TiledMapTileLayer) gameScreen.mainBoardStage.mainPlayer.map.getLayers().get(0);
                        TiledMapTileLayer.Cell cell = layer.getCell(0, 0);

                        cell.setTile(new StaticTiledMapTile(new TextureRegion(new Texture("WildCard/tile2.png"))));
                    }
                    combinationStartY=combinationEndY+10;
                    combinationEndY=combinationStartY+combinationHeight;
                }


            }
    }

    void animalTileEvent(int x, int y) {

        if((x>=stage.getRoot().getX()+70)&&(x<=stage.getRoot().getX()+combinationWidth+70)) {

            {
                y = y - 123;
                int combinationStartY = (int) stage.getRoot().getY();
                int combinationEndY = (int) (stage.getRoot().getY() + combinationHeight);
                for(int i = combinationImage.length-1; i>=0; i--)
                {
                    if((y>=combinationStartY)&&(y<=combinationEndY)) {
                        System.out.println("u clicked on an animal "+i);
                       // compination[i][1].setDrawable(new TextureRegionDrawable(new TextureRegion(new Texture("map.jpg"))));
                    }
                    combinationStartY=combinationEndY+10;
                    combinationEndY=combinationStartY+combinationHeight;
                }

            }

        }

    }
}
