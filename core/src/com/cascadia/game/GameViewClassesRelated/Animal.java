package com.cascadia.game.GameViewClassesRelated;

import com.badlogic.gdx.graphics.Texture;

public class Animal {
    private Animals type;
    private Texture img;
    private boolean counted = false;

    public Animal(Animals type, Texture img) {
        this.type = type;
        this.img = img;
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
        return img;
    }
}
