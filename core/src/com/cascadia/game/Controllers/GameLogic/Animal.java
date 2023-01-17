package com.cascadia.game.Controllers.GameLogic;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.cascadia.game.Enum.AnimalsEnum;
import com.cascadia.game.Enum.ModeEnum;

public class Animal extends Actor {
    private AnimalsEnum type;
    private Texture image;
    private boolean isCounted = false;


    public Animal(AnimalsEnum type, Texture image) {
        this.type = type;
        this.image = image;
    }


    /**
     * for Scoring
     * @param isCounted
     */
    public void setCounted(boolean isCounted) {
        this.isCounted = isCounted;
    }

    /**
     * for Scoring
     * @return
     */
    public boolean isCounted() {
        return isCounted;
    }

    public AnimalsEnum getType() {
        return type;
    }
    public Texture getImage() {
        return image;
    }
}
