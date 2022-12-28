package com.cascadia.game.Views.NewGameScreens;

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
import com.cascadia.game.GameViewClassesRelated.Player;

public class PlayerNameScreen implements Screen {
    final Cascadia cascadia;
    int playersNumber;
    Stage stage;
    TextArea[] playerNameArea;
    int textAreaWidth;
    int textAreaHeight;
    int distanceBetweenElements = 10;

    TextButton next;
    Stage nextButtonStage;

    public PlayerNameScreen(Cascadia cascadia, int playersNumber) {
        this.cascadia = cascadia;
        this.playersNumber = playersNumber;
        cascadia.players = new Player[playersNumber];
        textAreaWidth = 150;
        textAreaHeight = 30;
        stage = new Stage(new ScreenViewport());
        stage.getRoot().setPosition(cascadia.CANVAS_WIDTH / 2 - textAreaWidth / 2, cascadia.CANVAS_HEIGHT / 2);
        setPlayersNameArea();
        setNextButton();
    }

    private void setPlayersNameArea() {

        int positionY = textAreaHeight + distanceBetweenElements * 3;
        playerNameArea = new TextArea[playersNumber];
        for (int i = 0; i < playersNumber; i++) {
            playerNameArea[i] = cascadia.createTextArea("Player" + (i + 1), stage);
            playerNameArea[i].setPosition(0, positionY);
            positionY = positionY - (textAreaHeight + distanceBetweenElements);
        }
    }

    private void setNextButton() {
        nextButtonStage = new Stage(new ScreenViewport());
        nextButtonStage.getRoot().setPosition(stage.getRoot().getX(), stage.getRoot().getY() - textAreaHeight - distanceBetweenElements * 2);
        next = cascadia.createButton("Next", nextButtonStage);
        next.setPosition(0, 0);
    }

    //TODO add keyboardListner
//    public void keyboardInputListner(final TextArea player) {
//        Gdx.input.setInputProcessor(new InputAdapter() {
//            @Override
//            public boolean keyTyped(char character) {
//                System.out.println("typed key"+character);
//                player.setText(player.getText() + character);
//                return true;
//            }
//        });
//    }
//

    public void addNextButtonEvent() {
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {
                if ((x >= nextButtonStage.getRoot().getX()) && (x <= nextButtonStage.getRoot().getX() + next.getWidth())) {
                    if ((y >= stage.getRoot().getY() + 20) && (y <= stage.getRoot().getY() + 20 + next.getHeight())) {
                        setPlayersName();
                        cascadia.setScreen(new ModeScreen(cascadia));
                    }
                }
                dispose();
                return true;
            }
        });
    }

    private void setPlayersName() {
        for (int i = 0; i < playersNumber; i++) {
            cascadia.players[i] = new Player();
            cascadia.players[i].name = "Player" + i;
            cascadia.players[i].id = i + 1;
            cascadia.players[i].isMain = false;
        }
        cascadia.players[0].isMain = true;
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        cascadia.setBackground();
        cascadia.batch.begin();
        stage.draw();
        nextButtonStage.draw();
        addNextButtonEvent();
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
