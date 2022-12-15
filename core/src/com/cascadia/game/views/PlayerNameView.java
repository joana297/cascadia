package com.cascadia.game.views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextArea;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.GameViewClassesRelated.Player;

import javax.swing.*;

public class PlayerNameView implements Screen {
    final Cascadia cascadia;
    int playersNumber;
    Stage stage;
    TextArea player1;
    TextArea player2;
    TextArea player3;
    TextArea player4;
    //next button
    TextButton next;
    Stage nextButtonStage;

    public TextArea addTextArea(String label) {
        Skin mySkin = new Skin(Gdx.files.internal("skin/flat-earth/skin/flat-earth-ui.json"));
        TextArea bt = new TextArea(label, mySkin);
        stage.addActor(bt);
        return bt;
    }

    public void initializeVariables() {
        Skin mySkin = new Skin(Gdx.files.internal("skin/flat-earth/skin/flat-earth-ui.json"));

        player1 = addTextArea("Player 1");
        player2 = addTextArea("Player 2");

        switch (playersNumber) {
            case 2:
                player1.setPosition(0, player1.getHeight() + 10);
                player2.setPosition(0, 0);
                break;
            case 3:
                player3 = addTextArea("Player 3");
                player1.setPosition(0, player1.getHeight() * 2 + 20);
                player2.setPosition(0, player1.getHeight() + 10);
                player3.setPosition(0, 0);
                break;
            case 4:
                player3 = addTextArea("Player 3");
                player4 = addTextArea("Player 4");
                player1.setPosition(0, player1.getHeight() * 3 + 30);
                player2.setPosition(0, player1.getHeight() * 2 + 20);
                player3.setPosition(0, player1.getHeight() + 10);
                player4.setPosition(0, 0);
                break;
            default:
                System.out.println("nothing else matters");
        }
        //TODO
        //click next
        // cascadia.players[1]= bt.getTex
        //next button initialize
        next = new TextButton("Next", mySkin);
        nextButtonStage = new Stage(new ScreenViewport());
        nextButtonStage.addActor(next);
        next.setPosition(0, 0);

    }

    public void keyboardInputListner(final TextArea player) {
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean keyTyped(char character) {
                System.out.println(character);
                player.setText(player.getText() + character);
                return true;
            }
        });
    }

    public void twoPlayers(int x, int y) {
        if ((y <= stage.getRoot().getY()) && (y >= stage.getRoot().getY() - player2.getHeight())) {

            player2.setText("");
            keyboardInputListner(player2);

        }
        if ((y <= stage.getRoot().getY() - player2.getHeight() - 10) && (y >= stage.getRoot().getY() - player2.getHeight() - 10 - player1.getHeight())) {

            player1.setText("");
            keyboardInputListner(player1);
        }
    }

    public void threePlayer(int x, int y) {
        if ((y <= stage.getRoot().getY()) && (y >= stage.getRoot().getY() - player3.getHeight())) {

            player3.setText("");
            keyboardInputListner(player3);

        }
        if ((y <= stage.getRoot().getY() - player3.getHeight() - 10) && (y >= stage.getRoot().getY() - player3.getHeight() - 10 - player2.getHeight())) {

            player2.setText("");
            keyboardInputListner(player2);
        }
        if ((y <= stage.getRoot().getY() - player2.getHeight() - player3.getHeight() - 20) && (y >= stage.getRoot().getY() - player3.getHeight() - player2.getHeight() - 20 - player1.getHeight())) {

            player1.setText("");
            keyboardInputListner(player1);
        }
    }

    public void fourPlayer(int x, int y) {
        if ((y <= stage.getRoot().getY()) && (y >= stage.getRoot().getY() - player4.getHeight())) {

            player4.setText("");
            keyboardInputListner(player4);

        }
        if ((y <= stage.getRoot().getY() - player4.getHeight() - 10) && (y >= stage.getRoot().getY() - player4.getHeight() - 10 - player3.getHeight())) {

            player3.setText("");
            keyboardInputListner(player3);
        }
        if ((y <= stage.getRoot().getY() - player4.getHeight() - player3.getHeight() - 20) && (y >= stage.getRoot().getY() - player4.getHeight() - player3.getHeight() - 20 - player2.getHeight())) {

            player2.setText("");
            keyboardInputListner(player2);
        }
        if ((y <= stage.getRoot().getY() - player4.getHeight() - player3.getHeight() - player2.getHeight() - 30) && (y >= stage.getRoot().getY() - player4.getHeight() - player3.getHeight() - player2.getHeight() - 30 - player1.getHeight())) {

            player1.setText("");
            keyboardInputListner(player1);
        }
    }

    public void switchPlayers(int x, int y) {
        switch (playersNumber) {
            case 2:
                twoPlayers(x, y);
                break;

            case 3:
                threePlayer(x, y);
                break;
            case 4:
                fourPlayer(x, y);
                break;
            default:
                System.out.println("nothing to do ");
        }
    }

    //TODO set up players Name
    public void createPlayersArray(Player[] players) {


        for (int i = 0; i < players.length; i++) {
            cascadia.players[i]=new Player();
            players[i].name = "mouna";
            players[i].id = i+1;
        }
    }


    public void addEvents() {

        Gdx.input.setInputProcessor(new InputAdapter() {


            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {
                if ((x >= nextButtonStage.getRoot().getX()) && (x <= nextButtonStage.getRoot().getX() + next.getWidth())) {
                    if ((y >= stage.getRoot().getY() + 20) && (y <= stage.getRoot().getY() + 20 + next.getHeight())) {

                        createPlayersArray(cascadia.players);
                        cascadia.setScreen(new ModeView(cascadia));
                    }
                }
                if ((x >= stage.getRoot().getX()) && (x <= stage.getRoot().getX() + player1.getWidth())) {
                    switchPlayers(x, y);

                }

                dispose();
                return true; // return true to indicate the event was handled
            }

        });
    }

    PlayerNameView(Cascadia cascadia, int playersNumber) {
        this.cascadia = cascadia;
        this.playersNumber = playersNumber;
        cascadia.players=new Player[playersNumber];

        stage = new Stage(new ScreenViewport());

        initializeVariables();
        stage.getRoot().setPosition(cascadia.CANVAS_WIDTH / 2 - player1.getWidth() / 2, cascadia.CANVAS_HEIGHT / 2);
        nextButtonStage.getRoot().setPosition(stage.getRoot().getX(), stage.getRoot().getY() - next.getHeight() - 20);


    }


    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0.2f, 1);

        cascadia.batch.begin();

        stage.draw();
        nextButtonStage.draw();
        addEvents();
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
