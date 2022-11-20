package com.cascadia.game;

import com.badlogic.gdx.*;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;


public class Cascadia extends Game {
    SpriteBatch batch;
    @Override
    public void create() {
         batch = new SpriteBatch();


    }
    @Override
    public void render() {

        batch.begin();

        batch.end();

    }

    @Override
    public void dispose() {
        batch.dispose();


    }


    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
    }

    @Override
    public void pause() {
        super.pause();
    }

    @Override
    public void resume() {
        super.resume();
    }

}
