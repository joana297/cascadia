package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.tiles.StaticTiledMapTile;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Controllers.GameLogic.*;
import com.cascadia.game.Views.GameScreen;


public class CombinationsStage extends InputAdapter {
    Cascadia cascadia;
    GameScreen gameScreen;
    MainGame mainGame;
    Combination combination;

    public Stage stage = new Stage(new ScreenViewport());

    int combinationHeight;
    int combinationWidth;

    Animal[] animalsCombination = new Animal[4];
    Wildcard[] wildcardsCombination = new Wildcard[4];
    Image[][] combinationImage = new Image[4][2];

    int distanceBetweenElement;


    public CombinationsStage(Cascadia cascadia, GameScreen gameScreen) {
        this.cascadia = cascadia;
        this.gameScreen = gameScreen;
        mainGame = gameScreen.mainGame;
        this.combination = mainGame.getCombination();

        //heigth responsive to the main board (10 between each combination
        combinationHeight = (gameScreen.boardHeight - 30) / 4;

        combinationHeight = 92; //62
        combinationWidth = 80; //62
        stage.getRoot().setPosition(gameScreen.boardX - combinationWidth * 2 - 30, gameScreen.boardY);

        createCombination();
    }


    void createCombination() {
        //TODO responsive
        int positionY = 0;
        int positionX = 100; //70
        for (int i = 0; i < 4; i++) {
//TODO event size and position has been changed

            wildcardsCombination[i] = combination.getWildcard(i);
            combinationImage[i][0] = new Image(mainGame.currentWildCardCombination[i].image);
            combinationImage[i][0].setSize(combinationWidth, combinationHeight);
            //combinationImage[i][0].setSize(combinationWidth, combinationHeight);
            combinationImage[i][0].setPosition(0, positionY);
            stage.addActor(combinationImage[i][0]);

            //TODO
            animalsCombination[i] = combination.getAnimal(i);
            combinationImage[i][1] = new Image(mainGame.currentAnimalCombination[i].image);
            combinationImage[i][1].setSize(combinationWidth - 30, combinationHeight - 30);
            //combinationImage[i][1].setSize(combinationWidth, combinationHeight);
            combinationImage[i][1].setPosition(positionX, positionY + distanceBetweenElement);
            stage.addActor(combinationImage[i][1]);
            positionY += combinationHeight + distanceBetweenElement;
        }
    }


    public void addEvent(int x, int y) {
        wildCardEvent(x, y);
        animalTileEvent(x, y);
    }

    void wildCardEvent(int x, int y) {

        if ((x >= stage.getRoot().getX()) && (x <= stage.getRoot().getX() + combinationImage[0][0].getWidth())) {
            y = y - 123;
            int combinationStartY = (int) stage.getRoot().getY();
            int combinationEndY = (int) (stage.getRoot().getY() + combinationHeight);
            for (int i = combinationImage.length - 1; i >= 0; i--) {
                if ((y >= combinationStartY) && (y <= combinationEndY)) {
                    System.out.println("u clicked on a wild Card number " + i);
                    // compination[i][0].setDrawable(new TextureRegionDrawable(new TextureRegion(new Texture("map.jpg"))));
                    //add wild card to the map

                    TiledMapTileLayer layer = (TiledMapTileLayer) gameScreen.mainBoardStage.mainPlayer.board.map.getLayers().get(0);
                    TiledMapTileLayer.Cell cell = layer.getCell(0, 0);

                    cell.setTile(new StaticTiledMapTile(new TextureRegion(new Texture("WildCard/tile2.png"))));
                }
                combinationStartY = combinationEndY + 10;
                combinationEndY = combinationStartY + combinationHeight;
            }


        }
    }

    void animalTileEvent(int x, int y) {

        if ((x >= stage.getRoot().getX() + 70) && (x <= stage.getRoot().getX() + combinationWidth + 70)) {

            {
                y = y - 123;
                int combinationStartY = (int) stage.getRoot().getY();
                int combinationEndY = (int) (stage.getRoot().getY() + combinationHeight);
                for (int i = combinationImage.length - 1; i >= 0; i--) {
                    if ((y >= combinationStartY) && (y <= combinationEndY)) {
                        System.out.println("u clicked on an animal " + i);
                        // compination[i][1].setDrawable(new TextureRegionDrawable(new TextureRegion(new Texture("map.jpg"))));
                    }
                    combinationStartY = combinationEndY + 10;
                    combinationEndY = combinationStartY + combinationHeight;
                }

            }

        }

    }

    public void update() {

        for (int i = 0; i < 0; i++) {
            //    combinationImage[i][0] = new Image(mainGame.currentWildCardCombination[i].image);
            //combinationImage[i][1] = new Image(new Texture("Animal/BEAR/tile.png"));
            combinationImage[i][0].setDrawable(new TextureRegionDrawable(new TextureRegion(mainGame.currentWildCardCombination[i].image)));
            combinationImage[i][1].setDrawable(new TextureRegionDrawable(new TextureRegion(mainGame.currentAnimalCombination[i].image)));

        }
        System.out.println("Combinations has been updated");
    }
}
