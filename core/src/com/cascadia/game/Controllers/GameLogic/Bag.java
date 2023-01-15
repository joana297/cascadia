package com.cascadia.game.Controllers.GameLogic;

import com.badlogic.gdx.graphics.Texture;
import com.cascadia.game.Enum.AnimalsEnum;
import com.cascadia.game.Enum.ModeEnum;

import java.util.HashMap;


public class Bag {

    private HashMap<Animal, Integer> animalHashMap;
    ModeEnum mode;


    public Bag(int amount, ModeEnum mode) {
        // fill the Bag
        createAnimals(amount);
        this.mode=mode;
    }

    /**
     * creates for each Type in AnimalsEnum a number (=amount) of Animals
     * @param amount
     */
    private void createAnimals(int amount) {
        animalHashMap = new HashMap<>();
        for (AnimalsEnum a : AnimalsEnum.values()) {
            animalHashMap.put(new Animal(a, new Texture("Animal/" + a + "/tile.png"),mode), amount);
        }
    }

    /**
     * returns random an Animal from the bag --> reduces the amount of this Animal in the bag by 1
     * only possible if amount of the Animal isn't 0
     * @return
     */

    public Animal getRandomAnimal() {
        int random = (int) ((animalHashMap.size()-1)*Math.random());
        AnimalsEnum animalType = AnimalsEnum.values()[random];
        Animal animal = null;

        for (Animal a : animalHashMap.keySet()) {
            if ((a.getType() == animalType) && (animalHashMap.get(a) > 0)) {
                int i = animalHashMap.get(a);
                i--;
                animalHashMap.put(a, i);
                //animalHashMap.replace(animal, i);
                animal = a;
                break;
            } else {

                //ToDo: get an StackOverflow if else-method is active - why?
                //ToDo: if animals of one type are empty getRandomAnimal() needs to be called again
               // getRandomAnimal();
            }
        }
        return animal;
    }

    /**
     * put Animal bag in the Bag --> increases the amount of this Animal in the bag by 1
     *  is used if Animals are removed from the combination or the player choose, one he can't place
     * @param a
     */

    public void addAnimal(Animal a) {
        int i = animalHashMap.get(a);
        i++;
        animalHashMap.put(a, i);
    }
}
