package com.cascadia.game.views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;

public class MenuView implements Screen {
    TextButton settings;
    TextButton impressum;
    TextButton play;
    TextButton resumeGame;
    Stage menu;
    Texture logo;
    final Cascadia cascadia;
    Button test;

    public TextButton addButton(String label) {
        Skin mySkin = new Skin(Gdx.files.internal("skin/flat-earth/skin/flat-earth-ui.json"));
        TextButton bt = new TextButton(label, mySkin);
        menu.addActor(bt);
        return bt;
    }

    public void initializeVariable() {
        test = new Button();
        logo = new Texture("map.jpg");
        //Setting button
        settings = addButton("Settings");
        settings.setPosition(0, 0);
        //play button
        play = addButton("Play");
        play.setPosition(0, settings.getHeight() + 10);
        //resum button
        resumeGame = addButton("Resume Game");
        resumeGame.setPosition(0, settings.getHeight() * 2 + 20);
        //impressium button
        impressum = addButton("Impressum");
        impressum.setPosition(0, settings.getHeight() * 3 + 30);
        menu.getRoot().setPosition(cascadia.CANVAS_WIDTH / 2 - settings.getWidth() / 2, cascadia.CANVAS_HEIGHT / 2);

    }

    public void addEvents() {
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {
                //on Click Settings Event
                if ((x >= menu.getRoot().getX()) && (x < menu.getRoot().getX() + settings.getWidth())) {
                    if ((y <= menu.getRoot().getY()) && (y >= menu.getRoot().getY() - settings.getHeight()))
                    {
                        System.out.println("You Clicked On Settings");
                    }
                }
                //on Click Play Event
                if ((x >= menu.getRoot().getX()) && (x < menu.getRoot().getX() + play.getWidth())) {
                    if ((y <= menu.getRoot().getY() - settings.getHeight() - 10) && (y >= menu.getRoot().getY() - settings.getHeight() - 10 - play.getHeight()))
                    {cascadia.setScreen(new PlayerNumberView(cascadia));}
                }
                //on Click Resume Game Event
                if ((x >= menu.getRoot().getX()) && (x < menu.getRoot().getX() + resumeGame.getWidth())) {
                    if ((y <= menu.getRoot().getY()-settings.getHeight()-play.getHeight()-20) && (y >= menu.getRoot().getY() -settings.getHeight()-play.getHeight()-20-resumeGame.getHeight()))
                    {
                        System.out.println("You Clicked On Resume Game");
                    }
                }
                //on Click Impressum Event
                if ((x >= menu.getRoot().getX()) && (x < menu.getRoot().getX() + impressum.getWidth())) {
                    if ((y <= menu.getRoot().getY()-settings.getHeight()-play.getHeight()-resumeGame.getHeight()-30) && (y >= menu.getRoot().getY()-settings.getHeight()-play.getHeight()-resumeGame.getHeight()-30-impressum.getHeight()))
                    {
                        System.out.println("You Clicked On Impressum");
                    }
                }


                dispose();
                return true;
            }

        });
    }

    MenuView(Cascadia cascadia) {
        this.cascadia = cascadia;
        menu = new Stage(new ScreenViewport());
        initializeVariable();
        addEvents();

    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0.2f, 1);

        cascadia.batch.begin();
        menu.draw();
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
