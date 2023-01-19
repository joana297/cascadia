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

    public int wildcardIndex;
    public int animalIndex;
    public boolean wildcardIsDisabled = false;
    public boolean animalIsDisabled = true;

    public boolean spikeNoCombi = false;
    public boolean spikeChangeAnimals = false;
    public int[] indexOfAnimalsToChange;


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
            Image wildcard = getWildcardImage(i);
            this.add(wildcard).width(87).height(100).padBottom(10).padTop(10);

            Image animal = getAnimalImage(i);
            this.add(animal).width(87).height(100).pad(10, 0, 10, 0);
            this.row();
        }
    }

    /**
     * returns the Image of the Wildcard from the Combination on the specified index
     * and adds click-function to this image
     * @param index
     * @return
     */
    private Image getWildcardImage(int index) {
        wildcardImg[index] = new Image(combination.getWildcards()[index].getImage());
        wildcardImg[index].addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (!wildcardIsDisabled) {
                    //Game Logic
                    wildcardIndex = index;
                    gameScreen.boardTable.getMainMapTable().wildcardIndex = wildcardIndex;
                    combination.setWildcardIndex(wildcardIndex);

                    //Screen Functions
                    gameScreen.boardTable.getMainMapTable().allowedTilesVisible(true);
                    gameScreen.gameplayButtonTable.spikeGroup.setVisible(false);

                    //normal function: no spike used (wildcardIndex and animalIndex are equal)
                    if (!spikeNoCombi) {
                        animalIsDisabled = true;
                        animalIndex = wildcardIndex;
                        gameScreen.boardTable.getMainMapTable().animalIndex = wildcardIndex;
                        combination.setAnimalsIndex(wildcardIndex);
                    }
                    //spike used
                    else {
                        mainGame.addSpike();
                        mainGame.getCurrentPlayer().subSpike();
                        gameScreen.gameplayButtonTable.useSpikeButton.setText(String.valueOf(mainGame.getCurrentPlayer().getSpikes()));
                    }
                }
            }
        });
        return wildcardImg[index];
    }

    /**
     * returns the Image of the Animal from the Combination on the specified index
     * and adds click-function to this image
     * @param index
     * @return
     */
    private Image getAnimalImage(int index) {
        Image animal = new Image(combination.getAnimals()[index].getImage());
        animalImg[index] = animal;
        animal.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (!animalIsDisabled) {
                    if (spikeNoCombi && !spikeChangeAnimals) {
                        animalIndex = index;
                        gameScreen.boardTable.getMainMapTable().animalIndex = animalIndex;
                        combination.setAnimalsIndex(animalIndex);
                    } else if (spikeChangeAnimals && !spikeNoCombi) {
                        indexOfAnimalsToChange[index] = index;
                    }
                }
            }
        });
        return animal;
    }


    /**
     * returns the image of the Wildcard from the combination table on the specified index,
     * sets the image in the combination table at this index to null
     * @param index
     * @return
     */
    public Image getWildcardImg(int index) {
        Image img = wildcardImg[index];
        wildcardImg[index] = null;
        return img;
    }

    /**
     * returns the image of the Animal from the combination table on the specified index,
     * sets the image in the combination table at this index to null
     * @param index
     * @return
     */
    public Image getAnimalImg(int index) {
        Image img = animalImg[index];
        animalImg[index] = null;
        return img;
    }

    /**
     * removes the Image of the Animal from the CombinationTable on the specified index
     * @param index
     */
    public void disposeAnimal(int index) {
        animalImg[index].remove();
    }

    /**
     * after using a spike and choosing the option to change certain Animals
     */
    public void changeAnimals() {
        spikeChangeAnimals = true;
        spikeNoCombi = false;

        wildcardIsDisabled = true;
        animalIsDisabled = false;
        indexOfAnimalsToChange = new int[]{-1, -1, -1, -1};

        gameScreen.gameplayButtonTable.removeAnimalsButton.setDisabled(false);
    }

    /**
     * reseting the Screen to default after using a spike and changing certain Animals
     */
    public void reset() {
        indexOfAnimalsToChange = new int[]{-1, -1, -1, -1};
        wildcardIsDisabled = false;
        animalIsDisabled = true;
        spikeChangeAnimals = false;
        spikeNoCombi = false;
    }
}
