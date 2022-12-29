package com.cascadia.game.GameViewClassesRelated;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.Null;

import java.util.ArrayList;

public class Combination {
    public Wildcard[] wildcards = {null,null,null,null};
    public Animals[] animals = new Animals[4];

    private boolean overPop;
    //hier fehlen noch Bag und die Animals
    public Combination(WildcardList wildcardList) {
        refill(wildcardList);
       // fillAnimals();
    }

    private void refill(WildcardList wildcardList) {
        for (int i = 0; i < 4; i++) {
            if (wildcards[i] == null) {
                wildcards[i] = wildcardList.getWildcard();
            }
        }

       // checkPop();
    }
//    public void fillAnimals()
//    {
//        for(int i=0;i<4;i++)
//        {
//            animals[i]=new Animal(Animals.BEAR,new Texture("Animal/Bear/tile.png"));
//        }
//    }
    public Wildcard[] getWildcards(){return wildcards;}
    public Wildcard getWildcard() {
        return wildcards[1];
    }
//    public Animal[] getAnimals(){return animals;}
//    public  Animal getAnimal(){return animals[1];}
}
