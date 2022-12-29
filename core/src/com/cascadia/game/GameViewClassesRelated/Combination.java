package com.cascadia.game.GameViewClassesRelated;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.Null;

import java.util.ArrayList;

public class Combination {
    private WildcardList wildcardList;
    private Bag bag;
    public Wildcard[] wildcards = {null,null,null,null};
    public Animal[] animals = {null,null,null,null};

    private boolean overPop;


    public Combination(WildcardList wildcardList, Bag bag) {
        this.wildcardList = wildcardList;
        this.bag = bag;
        refill();
    }

    private void refill() {
        for (int i = 0; i < 4; i++) {
            if (wildcards[i] == null) {
                wildcards[i] = wildcardList.getWildcard();
            }
            if (animals[i] == null) {
                animals[i] = bag.getRandomAnimal();
            }
        }

       // checkPop();
    }


    private void removeAnimals(int selected, Animal[] sameAnimals) {
        if (selected == 4) {
            for (Animal a : animals) {
                a = bag.getRandomAnimal();
            }
            for (Animal aSame : sameAnimals) {
                bag.addAnimal(aSame);
            }
        } else if (selected == 3) {
            for (Animal a : animals) {
                for (Animal aSame : sameAnimals) {
                    if (a == aSame) {
                        a = bag.getRandomAnimal();
                    }
                }
            }
            for (Animal aSame : sameAnimals) {
                bag.addAnimal(aSame);
            }
        }
    }

    private void checkPop() {
        Animal[] sameAnimals = new Animal[4];
        int equal = 1;

        for (int i = 1; i < 4; i++) {
            if (animals[0].getType() == animals[i].getType()) {
                sameAnimals[0] = animals[0];
                sameAnimals[i] = animals[i];
                equal++;
            }
        }
        if (equal == 1) {
            for (int i = 2; i < 4; i++) {
                if (animals[1].getType() == animals[i].getType()) {
                    sameAnimals[0] = animals[1];
                    sameAnimals[i - 1] = animals[i];
                    equal++;
                }
            }
        }
        removeAnimals(equal, sameAnimals);
    }

    public Wildcard[] getWildcards(){return wildcards;}
    public Wildcard getWildcard() {
        return wildcards[1];
    }
//    public Animal[] getAnimals(){return animals;}
//    public  Animal getAnimal(){return animals[1];}
}
