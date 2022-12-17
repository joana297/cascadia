package com.cascadia.game.Views.NewGameScreens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameScreen;

public class ModeScreen implements Screen {
    final Cascadia cascadia;
    Stage stage;
    TextButton modeA;
    TextButton modeB;
    TextButton modeC;
    TextButton modeD;


    public void initializeVariables() {
        stage.getRoot().setPosition(cascadia.CANVAS_WIDTH / 2, cascadia.CANVAS_HEIGHT / 2);
        modeA = cascadia.createButton("Mode A",stage);
        modeA.setPosition(0, modeA.getHeight() * 3 + 30);
        modeB = cascadia.createButton("Mode B",stage);
        modeB.setPosition(0, modeA.getHeight() * 2 + 20);
        modeC = cascadia.createButton("Mode C",stage);
        modeC.setPosition(0, modeA.getHeight() + 10);
        modeD = cascadia.createButton("Mode D",stage);
        modeD.setPosition(0, 0);

    }

    public void addEvents() {
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {
                if((x>=stage.getRoot().getX())&&(x<=stage.getRoot().getX()+modeA.getWidth())) {
                    if((y<=stage.getRoot().getY())&&(y>=stage.getRoot().getY()-modeD.getHeight())) {

                        System.out.println("mode D");
                       // cascadia.setScreen(new GameScreen(cascadia, 'D'));

                    }
                    if((y<=stage.getRoot().getY()-modeD.getHeight()-10)&&(y>=stage.getRoot().getY()-modeD.getHeight()-10-modeC.getHeight())) {
                        System.out.println("mode C");
                        // cascadia.setScreen(new GameScreen(cascadia, 'C'));

                    }
                    if((y<=stage.getRoot().getY()-modeD.getHeight()-modeC.getHeight()-20)&&(y>=stage.getRoot().getY()-modeD.getHeight()-modeC.getHeight()-20-modeB.getHeight())) {
                        System.out.println("mode B");
                        // cascadia.setScreen(new GameScreen(cascadia, 'B'));

                    }
                    if((y<=stage.getRoot().getY()-modeD.getHeight()-modeC.getHeight()-modeB.getHeight()-30)&&(y>=stage.getRoot().getY()-modeD.getHeight()-modeC.getHeight()-modeB.getHeight()-30-modeA.getHeight())) {
                        System.out.println("mode A");
                         cascadia.setScreen(new GameScreen(cascadia, 'A'));

                    }
                }
                dispose();
                return true; // return true to indicate the event was handled
            }

        });
    }

    ModeScreen(Cascadia cascadia) {
        this.cascadia = cascadia;

        stage = new Stage(new ScreenViewport());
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
        stage.draw();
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
