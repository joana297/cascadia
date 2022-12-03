package com.cascadia.game.views;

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

public class PlayerNameView implements Screen {
    final Cascadia cascadia;
    int playersNumber;
    Stage stage;
    TextArea player1;
    TextArea player2;
    TextArea player3;
    TextArea player4;
    public TextArea addTextArea(String label) {
        Skin mySkin = new Skin(Gdx.files.internal("skin/flat-earth/skin/flat-earth-ui.json"));
        TextArea bt = new TextArea(label, mySkin);
        stage.addActor(bt);
        return bt;
    }
    public void initializeVariables() {
        Skin mySkin = new Skin(Gdx.files.internal("skin/flat-earth/skin/flat-earth-ui.json"));

        player1=addTextArea("Player 1");
        player2=addTextArea("Player 2");

        switch (playersNumber) {
            case 2:
                player1.setPosition(0,player1.getHeight()+10);
                player2.setPosition(0,0);
                break;
            case 3:
                player3=addTextArea("Player 3");
                player1.setPosition(0,player1.getHeight()*2+20);
                player2.setPosition(0,player1.getHeight()+10);
                player3.setPosition(0,0);
                break;
            case 4:
                player3=addTextArea("Player 3");
                player4=addTextArea("Player 4");
                player1.setPosition(0,player1.getHeight()*3+30);
                player2.setPosition(0,player1.getHeight()*2+20);
                player3.setPosition(0,player1.getHeight()+10);
                player4.setPosition(0,0);
                break;
            default:
                System.out.println("nothing else matters");
        }

    }

    public void addEvents() {

        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {
                cascadia.setScreen(new ModeView(cascadia));
                dispose();
                return true; // return true to indicate the event was handled
            }

        });
    }

    PlayerNameView(Cascadia cascadia, int playersNumber) {
        this.cascadia = cascadia;
        this.playersNumber = playersNumber;
        stage = new Stage(new ScreenViewport());

        initializeVariables();
        stage.getRoot().setPosition(cascadia.CANVAS_WIDTH / 2 - player1.getWidth() / 2, cascadia.CANVAS_HEIGHT / 2);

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
        addEvents();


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
