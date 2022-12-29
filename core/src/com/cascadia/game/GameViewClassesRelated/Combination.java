package com.cascadia.game.GameViewClassesRelated;

import com.badlogic.gdx.utils.Null;

import java.util.ArrayList;

public class Combination {
    private Wildcard[] wildcards = {null,null,null,null};
    private Animals[] animals = new Animals[4];

    private boolean overPop;
    //hier fehlen noch Bag und die Animals
    public Combination(WildcardList wildcardList) {
        refill(wildcardList);
    }

    private void refill(WildcardList wildcardList) {
        for (int i = 0; i < 4; i++) {
            if (wildcards[i] == null) {
                wildcards[i] = wildcardList.getWildcard();
            }
        }
        /*
        for (Animal a: animals) {
            if (a = NULL) {
                a = super.AnimalStack.getAnimal();
            }
        }*/
       // checkPop();
    }

    public Wildcard getWildcard() {
        return wildcards[1];
    }
}
