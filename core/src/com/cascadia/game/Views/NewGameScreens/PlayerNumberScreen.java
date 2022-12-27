package com.cascadia.game.Views.NewGameScreens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;

public class PlayerNumberScreen implements Screen {
    final Cascadia cascadia;
    Stage stage;
    TextButton playerNumber2, playerNumber3, playerNumber4;
    int distanceBetweenElement = 10;

    public PlayerNumberScreen(final Cascadia cascadia) {
        this.cascadia = cascadia;
        stage = new Stage(new ScreenViewport());
        initializeVariables();
        addEvents();
    }

    public void initializeVariables() {
        //set stage position in the middle of the screen
        stage.getRoot().setPosition(cascadia.CANVAS_WIDTH / 2, cascadia.CANVAS_HEIGHT / 2);
        //create Buttons
        playerNumber2 = cascadia.createButton("2", stage);
        playerNumber3 = cascadia.createButton("3", stage);
        playerNumber4 = cascadia.createButton("4", stage);
        //set button position related to the stage
        playerNumber4.setPosition(0, 0);
        playerNumber3.setPosition(0, playerNumber2.getHeight() + distanceBetweenElement);
        playerNumber2.setPosition(0, (playerNumber2.getHeight() + distanceBetweenElement) * 2);
    }

    public void addEvents() {
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {
                int startX = (int) stage.getRoot().getX();
                int endX = (int) (stage.getRoot().getX() + playerNumber2.getWidth());

                int buttonHeight = (int) playerNumber2.getHeight();
                int startY = (int) stage.getRoot().getY();
                int endY = (int) (stage.getRoot().getY() - playerNumber4.getHeight());

                if ((x >= startX) && (x <= endX)) {
                    if ((y <= startY) && (y >= endY)) {
                        cascadia.setScreen(new PlayerNameScreen(cascadia, 4));
                    }
                    startY = endY - distanceBetweenElement;
                    endY = startY - buttonHeight;
                    if ((y <= startY) && (y >= endY)) {
                        cascadia.setScreen(new PlayerNameScreen(cascadia, 3));
                    }
                    startY = endY - distanceBetweenElement;
                    endY = startY - buttonHeight;
                    if ((y <= startY) && (y >= endY)) {
                        cascadia.setScreen(new PlayerNameScreen(cascadia, 2));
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
