package com.cascadia.game.GameViewClassesRelated;

import com.badlogic.gdx.graphics.Texture;
import java.io.File;
import java.util.ArrayList;

public class StartcardList {
    private ArrayList<Startcard> startcards;

    public StartcardList() {
        startcards = new ArrayList<Startcard>();
        for (int i = 1; i < 6; i++) {
            startcards.add(new Startcard(i));
        }
        sort();
    }

    private void sort() {
        //changes the order of the tiles in the list automatically after creating them
        ArrayList<Startcard> temp = new ArrayList<Startcard>();
        while (startcards.size() > 0) {
            int index = (int) ((startcards.size()-1) * Math.random());
            temp.add(startcards.get(index));
            startcards.remove(index);
        }
        this.startcards = temp;
    }
    //return one random wildcard
    public Startcard getStartcard() {
        //removes a card from the StartcardList --> tile can't be used anymore in the list
        return startcards.remove(startcards.size() - 1);
    }
}