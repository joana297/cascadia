package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Controllers.GameLogic.*;
import com.cascadia.game.Views.GameScreen;


public class CombinationTable extends Table {

    private GameScreen gameScreen;
    private MainGame mainGame;
    private Combination combination;

    private Image[] wildcardImg = {null, null, null, null};
    private Image[] animalImg = {null, null, null, null};

    private int wildcardIndex = -1;
    private int animalIndex = wildcardIndex;
    public boolean wildcardIsDisabled = false;
    public boolean animalIsDisabled = true;


    public CombinationTable(Cascadia cascadia, GameScreen gameScreen) {
        mainGame = cascadia.getMainGame();
        this.gameScreen = gameScreen;
        getCombination();
    }

    public void getCombination() {
        this.clear();

        combination = mainGame.getCombination();
        gameScreen.gameplayButtonTable.removeAnimalsButton.setDisabled(!combination.isOverPop());

        for (int i = 0; i <combination.getWildcards().length; i++) {
            int index = i;

            Image wildcard = new Image(combination.getWildcards()[i].getImage());
            wildcardImg[i] = wildcard;
            wildcard.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    if (!wildcardIsDisabled) {
                        setWildcardIndex(index);
                        gameScreen.boardTable.getMainMapTable().wildcardIndex = wildcardIndex;
                        combination.setWildcardIndex(wildcardIndex);
                        setAnimalIndex(wildcardIndex);
                        gameScreen.boardTable.getMainMapTable().animalIndex = wildcardIndex;
                        combination.setAnimalsIndex(wildcardIndex);
                        System.out.println("WildcardIndex: " + wildcardIndex);
                        gameScreen.gameplayButtonTable.useSpikeButton.setDisabled(true);
                        gameScreen.gameplayButtonTable.spikeGroup.setVisible(false);
                        gameScreen.boardTable.getMainMapTable().allowedTilesVisible(true);
                    }
                }
            });
            this.add(wildcard).width(87).height(100).padBottom(10).padTop(10);


            Image animal = new Image(combination.getAnimals()[i].getImage());
            animalImg[i] = animal;
            animal.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    if (!animalIsDisabled) {
                        setAnimalIndex(index);
                        gameScreen.boardTable.getMainMapTable().animalIndex = animalIndex;
                        combination.setAnimalsIndex(animalIndex);
                        System.out.println("AnimalIndex: " + animalIndex);
                    }
                }
            });
            this.add(animal).width(87).height(100).pad(10, 0, 10, 0);
            this.row();
        }
    }

    public void setWildcardIndex(int i) {
        wildcardIndex = i;
    }
    public void setAnimalIndex(int i) {
        animalIndex = i;
    }

    public void setWildcardIsDisabled(boolean disabled) {
        this.wildcardIsDisabled = disabled;
    }
    public void setAnimalDisabled(boolean disabled) {
        this.animalIsDisabled = disabled;
    }

    /**
     * returns the image of the animal from the combination table on the specified index,
     * sets the image in the combination table at this index to null
     * @param index
     * @return
     */
    public Image getWildcardImg(int index) {
        Image img = wildcardImg[index];
        wildcardImg[index] = null;
        return img;
    }
    public Image getAnimalImg(int index) {
        Image img = animalImg[index];
        animalImg[index] = null;
        return img;
    }
    public void disposeAnimal(int index) {
        animalImg[index].remove();
    }
}
