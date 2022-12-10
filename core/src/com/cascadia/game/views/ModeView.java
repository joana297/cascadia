package com.cascadia.game.views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.GameViewClassesRelated.Player;

public class ModeView implements Screen {
    final Cascadia cascadia;
    Player players[];
    Stage stage;
    TextButton modeA;
    TextButton modeB;
    TextButton modeC;
    TextButton modeD;
    char mode;

    public TextButton addButton(String label) {
        Skin mySkin = new Skin(Gdx.files.internal("skin/flat-earth/skin/flat-earth-ui.json"));
        TextButton bt = new TextButton(label, mySkin);
        stage.addActor(bt);
        return bt;
    }

    public void initializeVariables() {
        stage.getRoot().setPosition(cascadia.CANVAS_WIDTH / 2, cascadia.CANVAS_HEIGHT / 2);

        modeA = addButton("Mode A");
        modeA.setPosition(0, modeA.getHeight() * 3 + 30);
        modeB = addButton("Mode B");
        modeB.setPosition(0, modeA.getHeight() * 2 + 20);
        modeC = addButton("Mode C");
        modeC.setPosition(0, modeA.getHeight() + 10);
        modeD = addButton("Mode D");
        modeD.setPosition(0, 0);

    }

    public void addEvents() {
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {
                cascadia.setScreen(new GameScreen(cascadia, mode, players));
                dispose();
                return true; // return true to indicate the event was handled
            }

        });
    }

    ModeView(Cascadia cascadia, Player players[]) {
        this.cascadia = cascadia;
        this.players = players;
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
