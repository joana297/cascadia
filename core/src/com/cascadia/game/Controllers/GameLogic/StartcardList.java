package com.cascadia.game.Controllers.GameLogic;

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

    /**
     * change the order of the Startcards, so it's different for each Player for each game
     */
    private void sort() {
        ArrayList<Startcard> temp = new ArrayList<Startcard>();
        while (startcards.size() > 0) {
            int index = (int) ((startcards.size()-1) * Math.random());
            temp.add(startcards.get(index));
            startcards.remove(index);
        }
        this.startcards = temp;
    }

    /**
     * removes a card from the StartcardList for example if it's set to a Board on the beginning of a game
     * this Startcard can't be got from the list again
     * @return
     */
    public Startcard getStartcard() {
        return startcards.remove(startcards.size() - 1);
    }
}