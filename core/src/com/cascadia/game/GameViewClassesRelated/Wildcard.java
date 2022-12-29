package com.cascadia.game.GameViewClassesRelated;

import com.badlogic.gdx.graphics.Texture;

public class Wildcard {
    private int id;
    private Areas[] areas;
    private Animals[] animals;
    private Animals animalOn;
    private boolean spike;
    public Texture image;
    private boolean counted = false;

    private boolean isOneArea;
private void setArea(Areas areas){
    this.areas= new Areas[]{areas, areas, areas, areas, areas, areas};
}
    private void setAreaAnimal(Animals animals){
this.animals=new Animals[]{animals};
    }
    public Wildcard(int id, Areas areas,boolean isOneArea, Animals animals, boolean spike, Texture image) {
        this.id = id;
        if(isOneArea) {
            setArea(areas);
            setAreaAnimal(animals);
        }
        this.spike = spike;
        this.image = image;
        this.isOneArea=isOneArea;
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
