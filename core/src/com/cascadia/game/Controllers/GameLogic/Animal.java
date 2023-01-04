package com.cascadia.game.Controllers.GameLogic;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.cascadia.game.Enum.AnimalsEnum;

public class Animal extends Actor {
    private AnimalsEnum type;
    public Texture image;
    private boolean counted = false;


    public boolean isPlacedInBoard = false;
    public int positionX;
    public int positionY;


    public Animal(AnimalsEnum type, Texture image) {
        this.type = type;
        this.image = image;
    }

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
