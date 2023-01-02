package com.cascadia.game.Controllers.GameLogic;

import com.badlogic.gdx.graphics.Texture;
import com.cascadia.game.Enum.AnimalsEnum;
import com.cascadia.game.Enum.AreasEnum;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

import java.awt.*;

public class Wildcard extends Actor {
    private int id;
    private AreasEnum[] areas;
    private AnimalsEnum[] animals;

    public Wildcard[] neighbours = {null,null,null,null,null,null};

    private Animal animalOn = null;
    private boolean spike;
    private Texture img;
    private boolean counted = false;
    public ClickListener listener = new ClickListener();

    public Wildcard(int id, AreasEnum[] areas, AnimalsEnum[] animals, boolean spike, Texture img) {
        this.id = id;
        this.areas = createAreas(areas);
        this.animals = animals;
        this.spike = spike;
        this.img = img;
        this.addListener(listener);
    }

    private AreasEnum[] createAreas(AreasEnum[] a) {
        AreasEnum[] areas = new AreasEnum[6];
        if (a.length == 1) {
            for (int i = 0; i < 6; i++) {
                areas[i] = a[0];
            }
        } else if (a.length == 2) {
            for (int i = 0; i < 3; i++) {
                areas[i] = a[0];
            }
            for (int i = 3; i < 6; i++) {
                areas[i] = a[1];
            }
        }
        return areas;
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
