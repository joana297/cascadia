package com.cascadia.game.Controllers.GameLogic;

import com.badlogic.gdx.graphics.Texture;
import com.cascadia.game.Enum.AnimalsEnum;
import com.cascadia.game.Enum.AreasEnum;

public class Wildcard {
    private int id;
    private AreasEnum[] areas;
    private AnimalsEnum[] animals;
    private Animal animalOn = null;
    private boolean spike;
    private Texture img;
    private boolean counted = false;

    public Wildcard(int id, AreasEnum[] areas, AnimalsEnum[] animals, boolean spike, Texture img) {
        this.id = id;
        this.areas = areas;
        this.animals = animals;
        this.spike = spike;
        this.img = img;
    }

    public boolean setAnimal(Animal animal) {
        boolean b = false;
        for (AnimalsEnum a : animals) {
            if (animal.getType() == a && animalOn==null) {
                this.animalOn = animal;
                b = true;
            }
        }
        return b;
    }

    public Animal getAnimal() {
        return animalOn;
    }

    public void setCounted(boolean counted) {
        this.counted = counted;
    }

    public boolean isCounted() {
        return counted;
    }

    public void rotate() {
        AreasEnum[] areaRotate = new AreasEnum[areas.length];

        areaRotate[0] = areas[areas.length-1];
        for (int i = 1; i < areas.length-1; i++) {
            areaRotate[i] = areas[i-1];
        }
        this.areas = areaRotate;
    }

    public AreasEnum[] getAreas() {
        return areas;
    }

    public int getId() {
        return id;
    }

    public Texture getImg() {
        return img;
    }
}
