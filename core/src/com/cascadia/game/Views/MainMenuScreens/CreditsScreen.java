package com.cascadia.game.Views.MainMenuScreens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextArea;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.MainMenuScreen;

public class CreditsScreen implements Screen {
    final Cascadia cascadia;
    TextArea credits;
    Stage stage;
    TextButton backButton;

    public CreditsScreen(Cascadia cascadia) {
        this.cascadia = cascadia;
        createCredit();
        createBackButton();
        addEvent();
    }

    private void createCredit() {
        stage = new Stage(new ScreenViewport());
        credits = new TextArea("www.kosmos.de ist ein Internetauftritt der Franckh-Kosmos Verlags-GmbH & Co. KG\n" +
                "Franckh-Kosmos Verlags-GmbH & Co. KG\n" +
                "Pfizerstraße 5 - 7\n" +
                "70184 Stuttgart\n" +
                "Tel: 0711/2191-0\n" +
                "Fax: 0711/2191-422\n" +
                "E-Mail: info@kosmos.de", cascadia.skin);
        credits.setHeight(200);
        credits.setWidth(200);
        stage.getRoot().setPosition(cascadia.CANVAS_WIDTH / 2 - credits.getWidth() / 2, cascadia.CANVAS_HEIGHT / 2);
        stage.addActor(credits);
    }

    private void createBackButton() {
        backButton = cascadia.createButton("Back", stage);
        backButton.setPosition(0, 0);
        credits.setPosition(0, backButton.getHeight() + 10);
    }

    private void addEvent() {
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {
                if ((x <= stage.getRoot().getX() + backButton.getWidth()) && (x >= stage.getRoot().getX())) {
                    if ((y <= stage.getRoot().getY()) && (y >= stage.getRoot().getY() - backButton.getHeight()))
                        cascadia.setScreen(new MainMenuScreen(cascadia));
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
    public void render(float delta) {
        cascadia.setBackground();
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
