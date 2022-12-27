package com.cascadia.game.Views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.utils.ScreenUtils;
import com.cascadia.game.Cascadia;

public class IntroScreen implements Screen {
    final Cascadia cascadia;
    float introTimeOut = 0;


    public IntroScreen(Cascadia cascadia) {
        this.cascadia = cascadia;
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        cascadia.setBackground();
        cascadia.batch.begin();
        introTimeOut += Gdx.graphics.getDeltaTime();
        cascadia.batch.draw(cascadia.cascadiaLogo, cascadia.CANVAS_WIDTH / 2 - cascadia.cascadiaLogo.getWidth() / 2, cascadia.CANVAS_HEIGHT / 2 - cascadia.cascadiaLogo.getHeight() / 2);
        cascadia.batch.end();
        //after 2 seconds go to Main Menu Screen
        if (introTimeOut > 2) {

            cascadia.setScreen(new MainMenuScreen(cascadia));
            dispose();

        }
    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {

    }
}
