package com.cascadia.game.GameViewClassesRelated;

import com.badlogic.gdx.graphics.Texture;

public class Wildcard {
    private int id;
    private Areas[] areas;
    private Animals[] animals;
    private Animals animalOn;
    private boolean spike;
    private Texture image;
    private boolean counted = false;

    public Wildcard(int id, Areas[] areas, Animals[] animals, boolean spike, Texture image) {
        this.id = id;
        this.areas = areas;
        this.animals = animals;
        this.spike = spike;
        this.image = image;
    }

    public void setAnimal(Animals animal) {
        this.animalOn = animalOn;
    }

    public Animals getAnimal() {
        return animalOn;
    }

    public void setCounted(boolean counted) {
        this.counted = counted;
    }

    public boolean getCounted() {
        return counted;
    }

    public void rotate() {
        Areas[] areaRotate = new Areas[areas.length];

        areaRotate[0] = areas[areas.length-1];
        for (int i = 1; i < areas.length-1; i++) {
            areaRotate[i] = areas[i-1];
        }
        this.areas = areaRotate;
    }

    public Areas[] getAreas() {
        return areas;
    }

    public int getId() {
        return id;
    }

}
