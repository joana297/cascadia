package com.cascadia.game.Controllers.GameLogic;

import com.badlogic.gdx.graphics.Texture;
import com.cascadia.game.Controllers.GameLogic.Wildcard;
import com.cascadia.game.Enum.AnimalsEnum;
import com.cascadia.game.Enum.AreasEnum;

import java.io.File;

public class Startcard {

    private Wildcard[] wildcards = {null, null, null};
    private static int id = 1;

    public Startcard(int cardNum) {
        String pathDir = "Startcards/Startcard" + cardNum + "/";
        wildcards[0] = createCardOne(pathDir);
        wildcards[1] = createCardThree(pathDir);
        wildcards[2] = createCardTwo(pathDir);
    }


    /**
     * creates the first Wildcard of the Startcard = the one on top
     * @param pathDir
     * @return
     */
    private Wildcard createCardOne(String pathDir) {
        Wildcard wildcard = null;
        AreasEnum[] outputArea = new AreasEnum[1];
        AnimalsEnum[] outputAnimal = new AnimalsEnum[1];

        for (AreasEnum area : AreasEnum.values()) {
            for (AnimalsEnum animal : AnimalsEnum.values()) {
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


    /**
     * creates the second Wildcard of the Startcard = the one on the left
     * @param pathDir
     * @return
     */
    private Wildcard createCardTwo(String pathDir) {
        Wildcard wildcard = null;

        AreasEnum[] outputArea = new AreasEnum[2];
        AnimalsEnum[] outputAnimal = new  AnimalsEnum[2];

        for (AreasEnum area : AreasEnum.values()) {
            for (int i = 0; i < AreasEnum.values().length; i++) {
                for (AnimalsEnum animal : AnimalsEnum.values()) {
                    for (int j = 0; j < AnimalsEnum.values().length; j++) {
                        outputArea[0] = area;
                        outputArea[1] = AreasEnum.values()[i];

                        outputAnimal[0] = animal;
                        outputAnimal[1] = AnimalsEnum.values()[j];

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


    /**
     * creates the third Wildcard of the Startcard = the one on the right
     * @param pathDir
     * @return
     */
    private Wildcard createCardThree(String pathDir) {
        Wildcard wildcard = null;

        AreasEnum[] outputArea = new AreasEnum[2];
        AnimalsEnum[] outputAnimal = new  AnimalsEnum[3];

        for (AreasEnum area : AreasEnum.values()) {
            for (int i = 0; i < AreasEnum.values().length; i++) {

                for (AnimalsEnum animal : AnimalsEnum.values()) {
                    for (int j = 0; j < AnimalsEnum.values().length; j++) {
                        for (int k = 0; k < AnimalsEnum.values().length; k++) {
                            outputArea[0] = area;
                            outputArea[1] = AreasEnum.values()[i];

                            outputAnimal[0] = animal;
                            outputAnimal[1] = AnimalsEnum.values()[j];
                            outputAnimal[2] = AnimalsEnum.values()[k];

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


    /**
     * returns the Wildcard on the index i
     * @param i
     * @return
     */
    public Wildcard getWildcard(int i) {
        return wildcards[i];
    }
}
