package com.cascadia.game.Controllers.GameLogic;

import com.badlogic.gdx.graphics.Texture;
import com.cascadia.game.Enum.AnimalsEnum;
import com.cascadia.game.Enum.AreasEnum;
import com.badlogic.gdx.scenes.scene2d.Actor;

public class Wildcard extends Actor {
    private int id;
    private AreasEnum[] areas;
    private AnimalsEnum[] animals;
    private boolean hasSpike;
    private Texture image;
    private Animal placedAnimal = null;
    private boolean isCounted;

    public Wildcard(int id, AreasEnum[] areas, AnimalsEnum[] animals, boolean spike, Texture img) {
        this.id = id;
        setAreas(areas);
        setAnimals(animals);
        this.hasSpike = spike;
        this.image = img;
    }

    /**
     * sets areas of the card depending on how many different there are
     * @param areas
     */
    private void setAreas(AreasEnum[] areas) {
        if (areas.length == 1) {
            setOneArea(areas);
        } else {
            setTwoAreas(areas);
        }
    }
    private void setTwoAreas(AreasEnum[] areas) {
        // set areas of the card with two different areas
        this.areas = new AreasEnum[6];
        for (int i = 0; i < 3; i++) {
            this.areas[i] = areas[0];
        }
        for (int i = 3; i < 6; i++) {
            this.areas[i] = areas[1];
        }
    }
    private void setOneArea(AreasEnum[] areas) {
        // set areas of the card with one area
        this.areas = new AreasEnum[6];
        for (int i = 0; i < 6; i++) {
            this.areas[i] = areas[0];
        }
    }


    /**
     * sets animals of the card depending on how many there are
     * @param animals
     */
    private void setAnimals(AnimalsEnum[] animals) {
        this.animals = new AnimalsEnum[animals.length];

        for (int i = 0; i < animals.length; i++) {
            this.animals[i] = animals[i];
        }
    }

    /**
     * placing an Animal on the Wildcard,
     * only allowed when there is no Animal already on the Card
     * and the Animal is allowed to be on the Card (check if it is in the Animal-Array)
     * @param animal
     */
    public void setAnimalOn(Animal animal) {
        for (AnimalsEnum a : animals) {
            if (animal.getType() == a && placedAnimal == null) {
                this.placedAnimal = animal;
            }
        }
    }


    /**
     * rotates the card (the areas on the card) one step clockwise
     */
    public void rotate() {
        AreasEnum[] areaRotate = new AreasEnum[areas.length];

        areaRotate[0] = areas[areas.length - 1];
        for (int i = 1; i < areas.length; i++) {
            areaRotate[i] = areas[i-1];
        }
        for (int i = 0; i < areaRotate.length; i++) {
            this.areas[i] = areaRotate[i];
        }
    }


    //getter and setter
    public AreasEnum[] getAreas() {
        return areas;
    }
    public AnimalsEnum[] getAnimals() {
        return animals;
    }
    public Animal getAnimalOn() {
       return placedAnimal;
    }
    public int getId() {
        return id;
    }
    public Texture getImage() {
        return image;
    }
    public boolean hasSpike() {
        return hasSpike;
    }

    public boolean isCounted() {
        return isCounted;
    }
    public void setCounted(boolean counted) {
        isCounted = counted;
    }
}
