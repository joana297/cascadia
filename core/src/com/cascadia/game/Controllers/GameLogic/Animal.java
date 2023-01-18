package com.cascadia.game.Controllers.GameLogic;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.cascadia.game.Enum.AnimalsEnum;

public class Animal extends Actor {
    private AnimalsEnum type;
    private Texture image;
    public boolean isCounted = false;


    public Animal(AnimalsEnum type, Texture image) {
        this.type = type;
        this.image = image;
    }


    /**
     * returns the type of the Animal
     * @return
     */
    public AnimalsEnum getType() {
        return type;
    }

    /**
     * returns the Image (= Texture) of the Animal
     * @return
     */
    public Texture getImage() {
        return image;
    }

    public boolean isCounted() {
        return isCounted;
    }
    public void setCounted(boolean counted) {
        isCounted = counted;
    }
}
