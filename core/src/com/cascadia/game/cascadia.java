package com.cascadia.game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;

public class cascadia extends Game {
    SpriteBatch batch;
    Texture img;
    int CANVAS_HEIGHT;
    int CANVAS_WIDTH;
    int th, tw;
    OrthographicCamera camera;

    @Override
    public void create() {
        batch = new SpriteBatch();

        img = new Texture("cascadiaLogo.jpeg");
        CANVAS_HEIGHT = Gdx.graphics.getHeight();
        CANVAS_WIDTH = Gdx.graphics.getWidth();


    }

    @Override
    public void render() {
        //RGBA
        //ScreenUtils.clear(0, 0, 0, 1);
        batch.begin();

        batch.draw(img, (CANVAS_WIDTH / 2) - 250, (CANVAS_HEIGHT / 2) - 250, 500, 500);

        batch.end();
    }

    @Override
    public void dispose() {
        //batch.dispose();
        //	img.dispose();
    }


}
