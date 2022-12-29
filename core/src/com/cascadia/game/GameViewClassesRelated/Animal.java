package com.cascadia.game.GameViewClassesRelated;

import com.badlogic.gdx.graphics.Texture;

public class Animal {
    private Animals type;
    public Texture image;
    private boolean counted = false;

    public Animal(Animals type, Texture image) {
        this.type = type;
        this.image = image;
    }

    public void setCounted(boolean counted) {
        this.counted = counted;
    }

    public boolean isCounted() {
        return counted;
    }

    public Animals getType() {
        return type;
    }

    public Texture getImg() {
        return image;
    }
}
