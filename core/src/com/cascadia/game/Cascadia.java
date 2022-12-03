package com.cascadia.game;

import com.badlogic.gdx.*;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.cascadia.game.views.IntroView;


public class Cascadia extends Game {
    public SpriteBatch batch;

    public BitmapFont font;

    @Override
    public void create() {
         batch = new SpriteBatch();
        batch = new SpriteBatch();
        font = new BitmapFont(); // use libGDX's default Arial font
        this.setScreen(new IntroView(this));

    }
    @Override
    public void render() {
        super.render(); // important!
//        batch.begin();
//
//        batch.end();

    }

    @Override
    public void dispose() {
        batch.dispose();
        font.dispose();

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
