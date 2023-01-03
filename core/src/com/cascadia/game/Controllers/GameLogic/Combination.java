package com.cascadia.game.Controllers.GameLogic;

import com.cascadia.game.Enum.AnimalsEnum;
import com.badlogic.gdx.scenes.scene2d.InputEvent;

public class Combination {
    public Wildcard[] wildcards = {null, null, null, null};
    public Animal[] animals = {null, null, null, null};

    private final WildcardList wildcardList;
    public final Bag bag;
    private Animal[] changeAnimals;
    private boolean overPop;


    public Combination(WildcardList wildcardList, Bag bag) {
        this.wildcardList = wildcardList;
        this.bag = bag;
        refill();
    }

    //get four combination
    public void refill() {
        for (int i = 0; i < 4; i++) {
            if (wildcards[i] == null) {
                wildcards[i] = wildcardList.getWildcard();
            }
            if (animals[i] == null) {
                animals[i] = bag.getRandomAnimal();
            }
        }
        checkPop();
    }

    /**
     * check if animals are over populated (not same 4 animals)
     */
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

    public void removeAnimals(int selected, Animal[] sameAnimals) {
        if (selected == 4) {
            for (Animal a : animals) {
                a = bag.getRandomAnimal();
            }
            for (Animal aSame : sameAnimals) {
                bag.addAnimal(aSame);
            }
        } else if (selected == 3) {
            this.changeAnimals = sameAnimals;
            overPop = true;
        }
    }

    public Wildcard[] getWildcards() {
        return wildcards;
    }

    public Wildcard getWildcard(int i) {
        return wildcards[i];
    }

    public Animal[] getAnimals() {
        return animals;
    }

    public Animal getAnimal(int i) {
        return animals[i];
    }

    //TODO
    public Wildcard[] getFourWildCardCombination() {
        Wildcard[] wildcards = new Wildcard[4];
        for (int i = 0; i < 4; i++) {
            wildcards[i]=getWildcard(i);
        }
        return wildcards;
    }

    public Animal[] getFourAnimalCombination() {
        Animal[] animals = new Animal[4];
        for (int i = 0; i < 4; i++) {
            animals[i]=getAnimal(i);
        }
        return animals;
    }

}
