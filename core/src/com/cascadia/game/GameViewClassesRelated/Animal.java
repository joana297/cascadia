package com.cascadia.game.GameViewClassesRelated;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

public class Animal extends Actor {
    private Animals type;
    private Texture image;
    private boolean counted = false;
    public ClickListener listener = new ClickListener();



    public Animal(Animals type, Texture image) {
        this.type = type;
        this.image = image;
        this.addListener(listener);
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
