package com.cascadia.game.GameViewClassesRelated;

import com.badlogic.gdx.graphics.Texture;

import java.io.File;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

public class Bag {
    private AbstractMap<Animal, Integer> animalMap;

    public Bag(int amount) {
        createAnimals(amount);
    }

    private void createAnimals(int amount) {
        /*animalMap = new AbstractMap<Animal, Integer>() {
            @Override
            public Set<Entry<Animal, Integer>> entrySet() {
                return null;
            }
        };
         */
    }

    public void getRandomAnimal() {

    }
}
