package com.cascadia.game.views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.ScreenUtils;
import com.cascadia.game.Cascadia;

public class IntroView implements Screen {
    final Cascadia cascadia;
    OrthographicCamera camera;
    public IntroView(Cascadia cascadia) {
        this.cascadia = cascadia;

        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 480);
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0.2f, 1);

        camera.update();
        cascadia.batch.setProjectionMatrix(camera.combined);

        cascadia.batch.begin();
        cascadia.font.draw(cascadia.batch, "Welcome to Drop!!! ", 100, 150);
        cascadia.font.draw(cascadia.batch, "Tap anywhere to begin!", 100, 100);
        cascadia.batch.end();

        if (Gdx.input.isTouched()) {
            cascadia.setScreen(new MenuView(cascadia));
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
