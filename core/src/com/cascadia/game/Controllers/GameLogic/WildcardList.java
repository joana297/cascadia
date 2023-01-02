package com.cascadia.game.Controllers.GameLogic;

import com.badlogic.gdx.graphics.Texture;
import com.cascadia.game.Enum.AnimalsEnum;
import com.cascadia.game.Enum.AreasEnum;

import java.io.File;
import java.util.ArrayList;

public class WildcardList {
    private ArrayList<Wildcard> wildcards;
    private int id = 1;

    public WildcardList() {
        wildcards = new ArrayList<>();
        createCardsOneArea();
        createCardsTwoAreasTwoAnimals();
        createCardsTwoAreasThreeAnimals();
    }
    private void createCardsOneArea() {
        AreasEnum[] outputArea=new AreasEnum[1];
        AnimalsEnum[] outputAnimal=new AnimalsEnum[1];
        for (AreasEnum area : AreasEnum.values()) {
            for (AnimalsEnum animal : AnimalsEnum.values()) {
                outputArea[0]=area;
                outputAnimal[0]=animal;
                if (new File("Wildcard/OneArea/" + area + "/" + animal + ".png").isFile()) {
                    wildcards.add(new Wildcard(id, outputArea, outputAnimal, true, new Texture("Wildcard/OneArea/" + area + "/" + animal + ".png")));
                    id++;
                }
                if (new File("Wildcard/OneArea/" + area + "/" + animal + "1.png").isFile()) {

                    wildcards.add(new Wildcard(id, outputArea, outputAnimal, true, new Texture("Wildcard/OneArea/" + area + "/" + animal + "1.png")));
                    id++;
                }
            }
        }
    }
    private void createCardsTwoAreasTwoAnimals() {
        AreasEnum[] outputArea=new AreasEnum[2];
        AnimalsEnum[] outputAnimal=new AnimalsEnum[2];
        for (AreasEnum area : AreasEnum.values()) {
            for (int i = 0; i < AreasEnum.values().length; i++) {
                String pathDir = "Wildcard/TwoAreas/" + area + "_" + AreasEnum.values()[i] + "/";
                if (new File(pathDir).isDirectory()) {
                    for (AnimalsEnum animal : AnimalsEnum.values()) {
                        for (int j = 0; j < AnimalsEnum.values().length; j++) {
                            outputArea[0]=area;
                            outputAnimal[0]=animal;
                            outputArea[1]= AreasEnum.values()[i];
                            outputAnimal[1]= AnimalsEnum.values()[j];
                            String path = pathDir +  animal + "_" + AnimalsEnum.values()[j] + ".png";
                            if (new File(path).isFile()) {
                                wildcards.add(new Wildcard(id, outputArea, outputAnimal, false, new Texture(path)));
                                id++;
                            }
                        }
                    }
                }
            }
        }
    }
    private void createCardsTwoAreasThreeAnimals() {
        AreasEnum[] outputArea=new AreasEnum[2];
        AnimalsEnum[] outputAnimal=new AnimalsEnum[3];
        for (AreasEnum area : AreasEnum.values()) {
            for (int i = 0; i < AreasEnum.values().length; i++) {
                String pathDir = "Wildcard/TwoAreas/" + area + "_" + AreasEnum.values()[i] + "/";
                if (new File(pathDir).isDirectory()) {
                    for (AnimalsEnum animal : AnimalsEnum.values()) {
                        for (int j = 0; j < AnimalsEnum.values().length; j++) {
                            for (int k = 0; k < AnimalsEnum.values().length; k++) {
                                outputArea[0]=area;
                                outputAnimal[0]=animal;
                                outputArea[1]= AreasEnum.values()[i];
                                outputAnimal[1]= AnimalsEnum.values()[j];
                                outputAnimal[2]= AnimalsEnum.values()[k];
                                String path = pathDir +  animal + "_" + AnimalsEnum.values()[j] + "_" + AnimalsEnum.values()[k] + ".png";
                                if (new File(path).isFile()) {
                                    wildcards.add(new Wildcard(id, outputArea, outputAnimal, false, new Texture(path)));
                                    id++;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    //TODO check if the wildCard has been used --> not necessary bc of method getWildcard()
    //sort has to be public and called after creating the list bc if called in the constructor, tiles are sorted before all of them are created
    public void sort() {
        //changes the order of the tiles in the list automatically after creating them
        ArrayList<Wildcard> temp = wildcards;
        wildcards = new ArrayList<>();

        for (int i = 0; i < temp.size(); i++) {
            int index = (int) (85 * Math.random());
            for (Wildcard w : temp) {
                if (w.getId() == index) {
                    wildcards.add(w);
                    temp.remove(w);
                    break;
                }
            }
        }
    }
    //return one random wildcard
    public Wildcard getWildcard() {
        //removes a card from the wildcardlist --> can't be used anymore in the list
        return wildcards.remove(wildcards.size() - 1);
    }

    public int getSize() {
        return wildcards.size();
    }

}
