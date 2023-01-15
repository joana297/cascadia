package com.cascadia.game.Controllers.GameLogic;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.cascadia.game.Controllers.GameLogic.modeLogic.Mode;
import com.cascadia.game.Controllers.GameLogic.modeLogic.ModeA.BearA;
import com.cascadia.game.Enum.AnimalsEnum;
import com.cascadia.game.Enum.ModeEnum;

public class Animal extends Actor {
    private AnimalsEnum type;
    public Texture image;
    private boolean counted = false;


    //for scoring purpuse

    static Mode modeInstructions;


    public boolean isPlacedInBoard = false;
    public int positionX;
    public int positionY;


    public Animal(AnimalsEnum type, Texture image, ModeEnum mode) {
        this.type = type;
        this.image = image;

        //for scoring purpusse
        //setMode(mode);
    }

    /*void  setMode(ModeEnum mode)
    {
        switch (mode) {
            case A:
                setAnimalMode();
            default:
                System.out.println("no matching Mode ");
        }
    }
    void setAnimalMode()
    {
        switch (type)
        {
            case BEAR: modeInstructions=new BearA();
        }
    }*/
    /**
     * for Scoring
     * @param counted
     */

    public void setCounted(boolean counted) {
        this.counted = counted;
    }

    /**
     * for Scoring
     * @return
     */

    public boolean isCounted() {
        return counted;
    }

    public AnimalsEnum getType() {
        return type;
    }

    public Texture getImg() {
        return image;
    }
}
