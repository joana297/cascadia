package com.cascadia.game.Controllers.GameLogic;

import com.cascadia.game.Enum.AnimalsEnum;
import com.badlogic.gdx.scenes.scene2d.InputEvent;

public class Combination {
    public Wildcard[] wildcards = {null, null, null, null};
    public Animal[] animals = {null, null, null, null};

    private final WildcardList wildcardList;
    public final Bag bag;
    private int[] indexSameAnimals;
    private boolean overPop;


    public Combination(WildcardList wildcardList, Bag bag) {
        this.wildcardList = wildcardList;
        this.bag = bag;
        refill();
    }


    /**
     * get four combination
     * refills Wildcards and Animals at any point in the array where it's null
     */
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
     * check if animals are overpopulated and saves the indexes of the equal ones in an Array
     * if four equal animals --> removed and refilled automatically
     * if three equal animals --> set overPop=true, enable Button "remove equal Animals"
     * Player can choose if he wants to remove them
     * if two equal animal or all different --> no further options
     */
    private void checkPop() {
        int[] indexSameAnimals = new int[4];
        int equal = 1;

        for (int i = 1; i < 4; i++) {
            if (animals[0].getType() == animals[i].getType()) {
                indexSameAnimals[0] = 0;
                indexSameAnimals[i] = i;
                equal++;
            }
        }
        if (equal == 1) {
            for (int i = 2; i < 4; i++) {
                if (animals[1].getType() == animals[i].getType()) {
                    indexSameAnimals[0] = 1;
                    indexSameAnimals[i - 1] = i;
                    equal++;
                }
            }
        }


        if (equal == 4 ) {
            removeAnimals(indexSameAnimals);
        } else if (equal == 3) {
            this.indexSameAnimals = new int[3];
            for (int i = 0; i < 3; i++) {
                this.indexSameAnimals[i] = indexSameAnimals[i];
            }
            overPop = true;
        }
    }


    /**
     * hands over an int-Array with the indexes of the selected Animals
     * puts them bag in the bag and get new Animals
     * Player can call the function if overPop=true or if he uses a spike
     * @param indexSameAnimals
     */

    public void removeAnimals(int[] indexSameAnimals) {
        for (int i = 0; i < indexSameAnimals.length; i++) {
            bag.addAnimal(animals[indexSameAnimals[i]]);
            animals[indexSameAnimals[i]] = bag.getRandomAnimal();
        }
    }

    /**
     * for Clickevent --> the indexes of all clicked / selected Animals are saved in this array
     * @param indexSameAnimals
     */
    public void setIndexSameAnimals(int[] indexSameAnimals) {
        this.indexSameAnimals = indexSameAnimals;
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
