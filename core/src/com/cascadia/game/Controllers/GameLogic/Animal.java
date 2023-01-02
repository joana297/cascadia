package com.cascadia.game.Controllers.GameLogic;

import com.badlogic.gdx.graphics.Texture;
import com.cascadia.game.Enum.AnimalsEnum;

public class Animal {
    private AnimalsEnum type;
    public Texture image;
    private boolean counted = false;

    public Animal(AnimalsEnum type, Texture image) {
        this.type = type;
        this.image = image;
    }

    public void setCounted(boolean counted) {
        this.counted = counted;
    }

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
