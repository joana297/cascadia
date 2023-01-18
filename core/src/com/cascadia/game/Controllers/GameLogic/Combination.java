package com.cascadia.game.Controllers.GameLogic;

import com.cascadia.game.Enum.AnimalsEnum;

public class Combination {
    private final WildcardList wildcardList;
    public final Bag bag;
    public Wildcard[] wildcards = {null, null, null, null};
    public Animal[] animals = {null, null, null, null};
    private int wildcardIndex;
    private int animalIndex;
    private boolean overPop;
    private int[] indexSameAnimals;



    public Combination(WildcardList wildcardList, Bag bag) {
        this.wildcardList = wildcardList;
        this.bag = bag;
        refill();
    }

    public int sum(int a ,int b) {
        return  a+b;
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
        checkOverPopulation();
    }

    /**
     * check if animals are overpopulated and saves the indexes of the equal ones in an Array
     * if four equal animals --> removed and refilled automatically
     * if three equal animals --> set overPop=true, enable Button "remove equal Animals"
     * Player can choose if he wants to remove them
     * if two equal animal or all different --> no further options
     */
    private void checkOverPopulation() {
        int[] indexesOfAnimals = new int[4];
        int equal = 1;

        for (int i = 1; i < 4; i++) {
            if (animals[0].getType() == animals[i].getType()) {
                indexesOfAnimals[0] = 0;
                indexesOfAnimals[i] = i;
                equal++;
            }
        }
        if (equal == 1) {
            for (int i = 2; i < 4; i++) {
                if (animals[1].getType() == animals[i].getType()) {
                    indexesOfAnimals[0] = 1;
                    indexesOfAnimals[i - 1] = i;
                    equal++;
                }
            }
        }


        if (equal == 4 ) {
            setIndexSameAnimals(indexesOfAnimals);
            removeAnimals();
        } else if (equal == 3) {
            int[] indexes = new int[3];
            for (int i = 0; i < 3; i++) {
                indexes[i] = indexesOfAnimals[i];
            }
            setIndexSameAnimals(indexesOfAnimals);
            overPop = true;
        }
    }
    /**
     * setIndexSameAnimals() needs to be set before to hand over an int-Array with the indexes of the selected Animals
     * puts them bag in the bag and get new Animals
     * Player can call the function if overPop=true or if he uses a spike
     */

    public void removeAnimals() {
        for (int i = 0; i < indexSameAnimals.length; i++) {
            bag.addAnimal(animals[indexSameAnimals[i]]);
            animals[indexSameAnimals[i]] = bag.getRandomAnimal();
        }
        this.indexSameAnimals = new int[0];
        this.overPop = false;
        checkOverPopulation();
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
        Wildcard wildcardTemp = wildcards[i];
        wildcards[i] = null;
        return wildcardTemp;
    }
    public Animal[] getAnimals() {
        return animals;
    }

    /**
     * returns the animal from the combination on the specified index,
     * sets the animal in the combination at this index to null
     * @param i
     * @return
     */
    public Animal getAnimal(int i) {
        Animal animal = animals[i];
        animals[i] = null;
        return animal;
    }
    public AnimalsEnum getAnimalType (int index) {
        return animals[index].getType();
    }

    public boolean isOverPop() {
        return overPop;
    }

    public int getWildcardIndex() {
        return wildcardIndex;
    }

    public void setWildcardIndex(int wildcardIndex) {
        this.wildcardIndex = wildcardIndex;
    }

    public int getAnimalsIndex() {
        return animalIndex;
    }

    public void setAnimalsIndex(int animalIndex) {
        this.animalIndex = animalIndex;
    }
}
