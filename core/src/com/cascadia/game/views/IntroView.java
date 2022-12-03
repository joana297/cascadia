package com.cascadia.game.views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.ScreenUtils;
import com.cascadia.game.Cascadia;

public class IntroView implements Screen {
    final Cascadia cascadia;
    float time = 0;

    Texture logo;

    public IntroView(Cascadia cascadia) {
        this.cascadia = cascadia;


        logo = new Texture("cascadiaLogo.jpeg");
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {

        cascadia.batch.begin();
        time += Gdx.graphics.getDeltaTime();
        cascadia.batch.draw(logo, 100, 100);
        cascadia.batch.end();
        if (time > 2) {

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
