package com.cascadia.game.Controllers.GameLogic;

import java.util.ArrayList;

public class Board {
    private Startcard startcard;
    private Wildcard[][] wildcards;
    private Animal[][] animals;



    public Board(Startcard startcard)  {
        this.startcard = startcard;
        wildcards = new Wildcard[30][30];
        animals = new Animal[30][30];
        setStartcard(startcard);
    }

    private void setStartcard(Startcard startcard) {
        int x = 14;
        int y = 15;
        wildcards[x][y] = startcard.getWildcard(0);
        wildcards[x+1][y-1] = startcard.getWildcard(1);
        wildcards[x+1][y] = startcard.getWildcard(2);
    }

    public Startcard getStartcard() {
        return startcard;
    }

    public void setWildcard(Wildcard wildcard, int posX, int posY) {
        wildcards[posX][posY] = wildcard;
    }
    public Wildcard getWildcard(int posX, int posY) {
        return wildcards[posX][posY];
    }

    public void setAnimal(Animal animal, int posX, int posY) {
        animals[posX][posY] = animal;
    }
    public Animal getAnimal(Animal animal, int posX, int posY) {
        return animals[posX][posY];
    }


    public void getWildcards() {
        for (int i = 0; i < 30; i++) {
            for (int j = 0; j < 30; j++) {
                System.out.println(wildcards[i][j]);
            }
        }
    }

}
