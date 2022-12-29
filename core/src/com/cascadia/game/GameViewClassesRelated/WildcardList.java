package com.cascadia.game.GameViewClassesRelated;

import com.badlogic.gdx.graphics.Texture;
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
        for (Areas area : Areas.values()) {
            for (Animals animal : Animals.values()) {
                if (new File("Wildcard/OneArea/" + area + "/" + animal + ".png").isFile()) {
                    wildcards.add(new Wildcard(id, createAreas(area), createAnimals(animal), true, new Texture("Wildcard/OneArea/" + area + "/" + animal + ".png")));
                    id++;
                }
                if (new File("Wildcard/OneArea/" + area + "/" + animal + "1.png").isFile()) {
                    wildcards.add(new Wildcard(id, createAreas(area), createAnimals(animal), true, new Texture("Wildcard/OneArea/" + area + "/" + animal + "1.png")));
                    id++;
                }
            }
        }
    }
    private void createCardsTwoAreasTwoAnimals() {
        for (Areas area : Areas.values()) {
            for (int i = 0; i < Areas.values().length; i++) {
                String pathDir = "Wildcard/TwoAreas/" + area + "_" + Areas.values()[i] + "/";
                if (new File(pathDir).isDirectory()) {
                    for (Animals animal : Animals.values()) {
                        for (int j = 0; j < Animals.values().length; j++) {
                            String path = pathDir +  animal + "_" + Animals.values()[j] + ".png";
                            if (new File(path).isFile()) {
                                wildcards.add(new Wildcard(id, createAreas(area, Areas.values()[i]), createAnimals(animal, Animals.values()[j]), false, new Texture(path)));
                                id++;
                            }
                        }
                    }
                }
            }
        }
    }
    private void createCardsTwoAreasThreeAnimals() {
        for (Areas area : Areas.values()) {
            for (int i = 0; i < Areas.values().length; i++) {
                String pathDir = "Wildcard/TwoAreas/" + area + "_" + Areas.values()[i] + "/";
                if (new File(pathDir).isDirectory()) {
                    for (Animals animal : Animals.values()) {
                        for (int j = 0; j < Animals.values().length; j++) {
                            for (int k = 0; k < Animals.values().length; k++) {
                                String path = pathDir +  animal + "_" + Animals.values()[j] + "_" + Animals.values()[k] + ".png";
                                if (new File(path).isFile()) {
                                    wildcards.add(new Wildcard(id, createAreas(area, Areas.values()[i]), createAnimals(animal, Animals.values()[j], Animals.values()[k]), false, new Texture(path)));
                                    id++;
                                }
                            }
                        }
                    }
                }
            }
        }
    }


    private Areas[] createAreas(Areas a) {
        Areas[] areas = new Areas[6];
        for (int i = 0; i < 6; i++) {
            areas[i] = a;
        }
        return areas;
    }
    private Areas[] createAreas(Areas a1, Areas a2) {
        Areas[] areas = new Areas[6];
        for (int i = 0; i < 3; i++) {
            areas[i] = a1;
        }
        for (int i = 3; i < 6; i++) {
            areas[i] = a2;
        }
        return areas;
    }

    private Animals[] createAnimals(Animals a) {
        return new Animals[]{a};
    }
    private Animals[] createAnimals(Animals a1, Animals a2) {
        return new Animals[]{a1, a2};
    }
    private Animals[] createAnimals(Animals a1, Animals a2, Animals a3) {
        return new Animals[]{a1, a2, a3};
    }


    public void sort() {
        //changes the order of the tiles in the list automatically after creating them
        ArrayList<Wildcard> temp = wildcards;
        wildcards = new ArrayList<Wildcard>();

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

    public Wildcard getWildcard() {
        //change the list and get the last wild card of the list
        return wildcards.remove(wildcards.size() - 1);
    }

    public int getSize() {
        return wildcards.size();
    }
}
