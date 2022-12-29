package com.cascadia.game.GameViewClassesRelated;

import com.badlogic.gdx.graphics.Texture;

import java.util.HashMap;


public class Bag {

    private HashMap<Animal, Integer> animalHashMap;
    public Bag(int amount) {
        createAnimals(amount);
    }

    private void createAnimals(int amount) {
        animalHashMap = new HashMap<>();
        for (Animals a : Animals.values()) {
            animalHashMap.put(new Animal(a, new Texture("Animal/" + a + "/tile.png")), amount);
        }
    }

    public Animal getRandomAnimal() {
        /*int random = (int) ((animalHashMap.size()-1)*Math.random());
        Animal an = null;
        for (Animal a : animalHashMap.keySet()) {
            if ((a.getType() == Animals.values()[random]) && (animalHashMap.get(a) > 0)) {
                an = a;
                int i = animalHashMap.get(a);
                i--;
                animalHashMap.put(a, i);
                //animalHashMap.replace(a, i--);
                break;
            } else {
                getRandomAnimal();
            }
        }
        return an;*/
        return new Animal(Animals.BEAR, new Texture("Animal/BEAR/tile.png"));
    }

    public void addAnimal(Animal a) {

    }
}
