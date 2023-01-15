package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Controllers.GameLogic.*;


public class CombinationTable extends Table {

    private MainGame mainGame;
    private Combination combination;

    private Image[] wildcardImg = {null, null, null, null};
    private Image[] animalImg = {null, null, null, null};

    private int wildcardIndex;
    private int animalIndex;
    public boolean wildcardIsDisabled;
    public boolean animalIsDisabled;


    public CombinationTable(Cascadia cascadia) {
        mainGame = cascadia.getMainGame();
        getCombination();
    }

    public void getCombination() {
        this.clear();

        combination = mainGame.getCombination();

        for (int i = 0; i <combination.getWildcards().length; i++) {
            int index = i;

            Image wildcard = new Image(combination.getWildcards()[i].getImage());
            wildcardImg[i] = wildcard;
            wildcardIsDisabled = false;
            wildcard.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    if (!wildcardIsDisabled) {
                        setWildcardIndex(index);
                        combination.setWildcardIndex(index);
                        System.out.println("WildcardIndex: " + wildcardIndex);
                    }
                }
            });

            this.add(wildcard).width(87).height(100).padBottom(10).padTop(10);


            Image animal = new Image(combination.getAnimals()[i].getImg());
            animalImg[i] = animal;
            //animalIsDisabled = false;
            animal.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    if (!animalIsDisabled) {
                        setAnimalIndex(index);
                        combination.setAnimalsIndex(index);
                        System.out.println("AnimalIndex: " + animalIndex);
                    }
                }
            });
            this.add(animal).width(60).height(60).pad(25, 30, 25, 0);
            this.row();
        }
    }

    public int getWildcardIndex() {
        return wildcardIndex;
    }
    public void setWildcardIndex(int i) {
        wildcardIndex = i;
    }
    public int getAnimalIndex() {
        return animalIndex;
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
}
