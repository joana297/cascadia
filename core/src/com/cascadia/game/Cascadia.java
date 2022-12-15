package com.cascadia.game;

import com.badlogic.gdx.*;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.cascadia.game.GameViewClassesRelated.Player;
import com.cascadia.game.views.IntroView;


public class Cascadia extends Game {
    public SpriteBatch batch;
public Player[] players;
    public BitmapFont font;
public int CANVAS_HEIGHT,CANVAS_WIDTH;

    @Override
    public void create() {
        CANVAS_HEIGHT = Gdx.graphics.getHeight();
        CANVAS_WIDTH = Gdx.graphics.getWidth();
         batch = new SpriteBatch();

        font = new BitmapFont(); // use libGDX's default Arial font
        this.setScreen(new IntroView(this));

    }
    @Override
    public void render() {
        super.render();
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
