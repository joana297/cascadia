package com.cascadia.game.Views.MainMenuScreens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameScreen;
import com.cascadia.game.Views.MainMenuScreen;

public class SettingsScreen implements Screen {
    public final Cascadia cascadia;
    GameScreen gameScreen=null;
    Stage stage;
    TextButton backButton;

    public SettingsScreen(Cascadia cascadia) {
        this.cascadia = cascadia;
        stage = new Stage(new ScreenViewport());
        stage.getRoot().setPosition(cascadia.CANVAS_WIDTH / 2, cascadia.CANVAS_HEIGHT / 2);
        createSettings();
        createBackButton();
        addEvent();
    }
    public SettingsScreen(Cascadia cascadia, GameScreen gameScreen)
    {
        this.cascadia = cascadia;
        this.gameScreen=gameScreen;
        stage = new Stage(new ScreenViewport());
        stage.getRoot().setPosition(cascadia.CANVAS_WIDTH / 2, cascadia.CANVAS_HEIGHT / 2);
        createSettings();
        createBackButton();
        addEvent();
    }

    private void createSettings() {

    }

    private void createBackButton() {
        backButton = cascadia.createButton("back", stage);
        backButton.setPosition(0, 0);
    }

    private void addEvent() {
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {
                if ((x <= stage.getRoot().getX() + backButton.getWidth()) && (x >= stage.getRoot().getX())) {
                    if ((y <= stage.getRoot().getY()) && (y >= stage.getRoot().getY() - backButton.getHeight()))
                        System.out.println("u clicked on go back");
                    if(gameScreen==null) {
                        cascadia.setScreen(new MainMenuScreen(cascadia));
                    }
                    else
                    {
                        cascadia.setScreen(new GameScreen(cascadia));
                    }
                }
                dispose();
                return true;
            }
        });
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float v) {
        cascadia.setBackground();
        cascadia.batch.begin();
        stage.draw();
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
