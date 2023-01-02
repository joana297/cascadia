package com.cascadia.game.GameViewClassesRelated;

import com.badlogic.gdx.graphics.Texture;

import java.io.File;

public class Startcard {

    private Wildcard[] wildcards = {null, null, null};
    private static int id = 1;

    public Startcard(int cardNum) {
        String pathDir = "Startcards/Startcard" + cardNum + "/";
        wildcards[0] = createCardOne(pathDir);
        wildcards[1] = createCardThree(pathDir);
        wildcards[2] = createCardTwo(pathDir);

        wildcards[0].neighbours[0] = wildcards[1];
        wildcards[0].neighbours[5] = wildcards[2];
        wildcards[1].neighbours[3] = wildcards[0];
        wildcards[1].neighbours[4] = wildcards[2];
        wildcards[2].neighbours[2] = wildcards[0];
        wildcards[2].neighbours[1] = wildcards[1];
    }



    private Wildcard createCardOne(String pathDir) {
        Wildcard wildcard = null;
        Areas[] outputArea = new Areas[1];
        Animals[] outputAnimal = new Animals[1];

        for (Areas area : Areas.values()) {
            for (Animals animal : Animals.values()) {
                String path = pathDir + 1 + "_" + area + "_" + animal + ".png";
                if (new File(path).isFile()) {
                    outputArea[0] = area;
                    outputAnimal[0] = animal;
                    wildcard = new Wildcard(id, outputArea, outputAnimal, true, new Texture(path));
                    id++;
                }
            }
        }
        return wildcard;
    }

    private Wildcard createCardTwo(String pathDir) {
        Wildcard wildcard = null;

        Areas[] outputArea = new Areas[2];
        Animals[] outputAnimal = new  Animals[2];

        for (Areas area : Areas.values()) {
            for (int i = 0; i < Areas.values().length; i++) {
                for (Animals animal : Animals.values()) {
                    for (int j = 0; j < Animals.values().length; j++) {
                        outputArea[0] = area;
                        outputArea[1] = Areas.values()[i];

                        outputAnimal[0] = animal;
                        outputAnimal[1] = Animals.values()[j];

                        String path = pathDir + 3 + "_" + outputArea[0] + outputArea[1] + "_" + outputAnimal[0] + outputAnimal[1] + ".png";
                        if (new File(path).isFile()) {
                            wildcard = new Wildcard(id, outputArea, outputAnimal, false, new Texture(path));
                            id++;
                        }
                    }
                }
            }
        }
        for (int i = 0; i < 4; i++) {
            wildcard.rotate();
        }
        return wildcard;
    }

    private Wildcard createCardThree(String pathDir) {
        Wildcard wildcard = null;

        Areas[] outputArea = new Areas[2];
        Animals[] outputAnimal = new  Animals[3];

        for (Areas area : Areas.values()) {
            for (int i = 0; i < Areas.values().length; i++) {

                for (Animals animal : Animals.values()) {
                    for (int j = 0; j < Animals.values().length; j++) {
                        for (int k = 0; k < Animals.values().length; k++) {
                            outputArea[0] = area;
                            outputArea[1] = Areas.values()[i];

                            outputAnimal[0] = animal;
                            outputAnimal[1] = Animals.values()[j];
                            outputAnimal[2] = Animals.values()[k];

                            String path = pathDir + 2 + "_" + outputArea[0] + outputArea[1] + "_" + outputAnimal[0] + outputAnimal[1] + outputAnimal[2] + ".png";
                            if (new File(path).isFile()) {
                                wildcard = new Wildcard(id, outputArea, outputAnimal, false, new Texture(path));
                                id++;
                            }
                        }
                    }
                }
            }
        }
        for (int i = 0; i < 5; i++) {
            wildcard.rotate();
        }
        return wildcard;
    }

    public Wildcard getWildcard(int i) {
        return wildcards[i];
    }
}
