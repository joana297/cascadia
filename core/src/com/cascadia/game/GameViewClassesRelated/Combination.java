package com.cascadia.game.GameViewClassesRelated;

import com.badlogic.gdx.utils.Null;

import java.util.ArrayList;

public class Combination {
    private WildcardList wildcardList;
    private Bag bag;
    private Wildcard[] wildcards = {null,null,null,null};
    private Animal[] animals = {null,null,null,null};
    private boolean overPop;


    public Combination(WildcardList wildcardList, Bag bag) {
        this.wildcardList = wildcardList;
        this.bag = bag;
        refill();
    }

    private void refill() {
        for (int i = 0; i < 4; i++) {
            if (wildcards[i] == null) {
                wildcards[i] = wildcardList.getWildcard();
            }

            if (animals[i] == null) {
                animals[i] = bag.getRandomAnimal();
            }
        }
    }


       // checkPop();


}
