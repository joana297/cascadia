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
import com.cascadia.game.Enum.ModeEnum;
import com.cascadia.game.Views.GameScreen;

public class ModeScreen implements Screen {
    final Cascadia cascadia;
    Stage stage;

    TextButton[] mode = new TextButton[4];

    //TODO give size t the buttons
    int heigth = 42;
    int width = 106;
    int distanceBetweenElement = 10;

    ModeScreen(Cascadia cascadia) {
        this.cascadia = cascadia;
        stage = new Stage(new ScreenViewport());
        //center stage
        stage.getRoot().setPosition(cascadia.CANVAS_WIDTH / 2, cascadia.CANVAS_HEIGHT / 2);
        setModeArray();
        addEvents();
    }

    private void setModeArray() {
        int positionY = heigth + distanceBetweenElement;
        char modeCharacter = 'A';
        positionY *= 3;
        for (int i = 0; i < mode.length; i++) {
            mode[i] = cascadia.createButton("Mode" + modeCharacter, stage);
            System.out.println(mode[i].getWidth());
            mode[i].setPosition(0, positionY);
            positionY -= heigth + distanceBetweenElement;
            modeCharacter++;
        }
    }

    /**
     * on mode click initialize cascadia.mode and go to GameScreen
     */
    public void addEvents() {
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {
                int startX = (int) stage.getRoot().getX();
                int endX = (int) (stage.getRoot().getX() + width);
                int startY = (int) stage.getRoot().getY();
                int endY = (int) (stage.getRoot().getY() - heigth);
                if ((x >= startX) && (x <= endX)) {
                    if ((y <= startY) && (y >= endY)) {
                        cascadia.mode = ModeEnum.D;
                        cascadia.setScreen(new GameScreen(cascadia));
                    }
                    startY = endY - distanceBetweenElement;
                    endY = startY - heigth;
                    if ((y <= startY) && (y >= endY)) {
                        cascadia.mode = ModeEnum.C;
                        cascadia.setScreen(new GameScreen(cascadia));
                    }
                    startY = endY - distanceBetweenElement;
                    endY = startY - heigth;
                    if ((y <= startY) && (y >= endY)) {
                        cascadia.mode = ModeEnum.B;
                        cascadia.setScreen(new GameScreen(cascadia));
                    }
                    startY = endY - distanceBetweenElement;
                    endY = startY - heigth;
                    if ((y <= startY) && (y >= endY)) {
                        cascadia.mode = ModeEnum.A;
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
