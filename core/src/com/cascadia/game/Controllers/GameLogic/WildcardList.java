package com.cascadia.game.Controllers.GameLogic;

import com.badlogic.gdx.graphics.Texture;
import com.cascadia.game.Enum.AnimalsEnum;
import com.cascadia.game.Enum.AreasEnum;

import java.io.File;
import java.util.ArrayList;

public class WildcardList {
    private ArrayList<Wildcard> wildcards;
    private int id = 15; // 15 bc the other IDs before are reserved for the Startcards

    public WildcardList() {
        wildcards = new ArrayList<>();
        // fill the WildCardList
        createCardsOneArea();
        createCardsTwoAreasTwoAnimals();
        createCardsTwoAreasThreeAnimals();

        sort();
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

    /**
     * change the order of the cards, that it isn't the same for each game
     */
    private void sort() {
        ArrayList<Wildcard> temp = new ArrayList<>();
        while (wildcards.size() > 0) {
            int index = (int) ((wildcards.size()-1) * Math.random());
            temp.add(wildcards.get(index));
            wildcards.remove(index);
        }
        this.wildcards = temp;
    }


    /**
     * removes a Wildcard from the WildcardList (for example to put it in the Combination)
     * this Wildcard can't be got from the list again
     * @return
     */
    public Wildcard getWildcard() {
        return wildcards.remove(wildcards.size() - 1);
    }



    public int getSize() {
        return wildcards.size();
    }

    private boolean isInList(Wildcard wildcard)
    {
        return !wildcard.isPlaced;
    }

}
