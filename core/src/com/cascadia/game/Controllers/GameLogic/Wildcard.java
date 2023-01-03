package com.cascadia.game.Controllers.GameLogic;

import com.badlogic.gdx.graphics.Texture;
import com.cascadia.game.Enum.AnimalsEnum;
import com.cascadia.game.Enum.AreasEnum;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

public class Wildcard extends Actor {
    //main parameter
    public int id;
    public AreasEnum[] areas;
    public AnimalsEnum[] animals;
    public boolean hasSpike;
    public Texture image;
    public ClickListener listener = new ClickListener();


    //for Scoring purpose
    public boolean[] countedZone = {false, false, false, false, false, false};
    public Wildcard[] neighbours = {null, null, null, null, null, null};
    public boolean isAlllCounted = false;
    //to know if wildcard has been played yet
    public boolean isPlacedInCombination = false;
    public boolean isPlacedInBoard = false;
    public boolean isPlaced = isPlacedInBoard || isPlacedInCombination;
    public Animal placedAnimal = null;

    //wild card position in the board
    public int positionX;
    public int positionY;

    public Wildcard(int id, AreasEnum[] areas, AnimalsEnum[] animals, boolean spike, Texture img) {
        this.id = id;
        setAreas();
        this.animals = animals;
        this.hasSpike = spike;
        this.image = img;
        this.addListener(listener);
    }

    private void setAreas() {
        areas = new AreasEnum[6];
        if (areas.length == 1) {
            setOneArea();
        } else {
            setTwoAreas();
        }

    }

    private void setTwoAreas() {
        for (int i = 0; i < 3; i++) {
            areas[i] = areas[0];
        }
        for (int i = 3; i < 6; i++) {
            areas[i] = areas[1];
        }
    }

    private void setOneArea() {
        for (int i = 0; i < 6; i++) {
            areas[i] = areas[0];
        }
    }

    public boolean setAnimal(Animal animal) {
        boolean b = false;
        for (AnimalsEnum a : animals) {
            if (animal.getType() == a && placedAnimal == null) {
                this.placedAnimal = animal;
                b = true;
            }
        }
        return b;
    }



    public void rotate() {
        AreasEnum[] areaRotate = new AreasEnum[areas.length];

        areaRotate[0] = areas[areas.length - 1];
        for (int i = 1; i < areas.length - 1; i++) {
            areaRotate[i] = areas[i - 1];
        }
        this.areas = areaRotate;
    }

//    public Animal getAnimal() {
//        return placedAnimal;
//    }
//
//    public AreasEnum[] getAreas() {
//        return areas;
//    }
//
//    public int getId() {
//        return id;
//    }
//
//    public Texture getImage() {
//        return image;
//    }
    public void placeAnimalOnBoard(Animal animal,int positionX,int positionY)
    {
        if (animalCanBePlaced(animal))
        {
            placedAnimal=animal;
            animal.isPlacedInBoard=true;
            animal.positionX=positionX;
            animal.positionY=positionY;
        }
    }
    public boolean animalCanBePlaced(Animal animal)
    {
    if ((this.isPlaced)&&(placedAnimal==null))
    {
        return true;
    }
    return false;
    }
    public void placeWildCardInBoard(Wildcard wildcard,int positionX,int positionY,Player player)
    {
        isPlacedInBoard=true;
        isPlacedInCombination=false;
        this.positionX=positionX;
        this.positionY=positionY;
        if (hasSpike)
            player.spike++;


    }
}
