package com.cascadia.game.Views.MainMenuScreens;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.utils.ScreenUtils;
import com.cascadia.game.Cascadia;

public class ResumeGameScreen implements Screen {
    public final Cascadia cascadia;
    public ResumeGameScreen(Cascadia cascadia)
    {
        this.cascadia=cascadia;
    }
    @Override
    public void show() {

    }

    @Override
    public void render(float v) {
        ScreenUtils.clear(0, 0, 0.2f, 1);
        cascadia.batch.begin();

        cascadia.batch.end();
    }

    @Override
    public void resize(int i, int i1) {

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
