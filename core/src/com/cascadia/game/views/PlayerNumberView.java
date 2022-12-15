package com.cascadia.game.views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Event;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.List;
import com.badlogic.gdx.scenes.scene2d.ui.SelectBox;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;

public class PlayerNumberView implements Screen {
    final Cascadia cascadia;
    Stage number;
    TextButton b2, b3, b4;

    public TextButton addButton(String label) {
        Skin mySkin = new Skin(Gdx.files.internal("skin/flat-earth/skin/flat-earth-ui.json"));
        TextButton bt = new TextButton(label, mySkin);
        number.addActor(bt);
        return bt;
    }

    public void initializeVariables() {
        number.getRoot().setPosition(cascadia.CANVAS_WIDTH / 2, cascadia.CANVAS_HEIGHT / 2);
        b2 = addButton("2");
        b3 = addButton("3");
        b4 = addButton("4");
        b2.setPosition(0, b2.getHeight() * 2 + 20);
        b3.setPosition(0, b2.getHeight() + 10);
        b4.setPosition(0, 0);
    }

    public void addEvents() {
        Gdx.input.setInputProcessor(new InputAdapter() {


            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {

                if ((x >= number.getRoot().getX()) && (x <= number.getRoot().getX() + b2.getWidth())) {
                    if ((y <= number.getRoot().getY()) && (y >= number.getRoot().getY() - b4.getHeight())) {
                        cascadia.setScreen(new PlayerNameView(cascadia, 4));

                    }
                    if ((y <= number.getRoot().getY() - b4.getHeight() - 10) && (y >= number.getRoot().getY() - b4.getHeight() - 10 - b3.getHeight())) {
                        cascadia.setScreen(new PlayerNameView(cascadia, 3));
                    }
                    if ((y <= number.getRoot().getY() - b4.getHeight() - b3.getHeight() - 20) && (y >= number.getRoot().getY() - b4.getHeight() - b3.getHeight() - 20 - b2.getHeight())) {
                        cascadia.setScreen(new PlayerNameView(cascadia, 2));
                    }

                }


                dispose();
                return true; // return true to indicate the event was handled


            }
        });
    }

    PlayerNumberView(final Cascadia cascadia) {

        this.cascadia = cascadia;
        number = new Stage(new ScreenViewport());
        initializeVariables();
        addEvents();


    }


    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0.2f, 1);

        cascadia.batch.begin();
        number.draw();
        cascadia.batch.end();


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
