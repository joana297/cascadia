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

    public Animal placedAnimal = null;



    //for Scoring purpose
    public boolean[] countedZone = {false, false, false, false, false, false};
    public boolean isAlllCounted = false;
    //to know if wildcard has been played yet
    public boolean isPlacedInCombination = false;
    public boolean isPlacedInBoard = false;
    public boolean isPlaced = isPlacedInBoard || isPlacedInCombination;

    //wild card position in the board
    public int positionX;
    public int positionY;




    public Wildcard(int id, AreasEnum[] areas, AnimalsEnum[] animals, boolean spike, Texture img) {
        this.id = id;
        setAreas(areas);
        this.animals = animals;
        this.hasSpike = spike;
        this.image = img;
    }

    /**
     * set areas of the card depending on how many different there are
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
     * placing an Animal on the Wildcard
     * only allowed when there is no Animal already on the Card
     * and the Animal is allowed to be on the Card (check if it is in the Animal-Array)
     * @param animal
     */
    public void setAnimal(Animal animal) {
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
        for (int i = 1; i < areas.length - 1; i++) {
            areaRotate[i] = areas[i - 1];
        }
        for (int i = 0; i < areaRotate.length; i++) {
            this.areas[i] = areaRotate[i];
        }
    }

    // some get-Functions
    public Animal getAnimal() {
        return placedAnimal;
    }
    public AreasEnum[] getAreas() {
        return areas;
    }
    public int getId() {
        return id;
    }
    public Texture getImage() {
        return image;
    }




    /**
     *
     * @param animal
     * @param positionX
     * @param positionY
     */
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
