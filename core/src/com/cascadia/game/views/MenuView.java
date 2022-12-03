package com.cascadia.game.views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;

public class MenuView implements Screen {
    TextButton settings;
    TextButton play;
    TextButton resumeGame;
    SpriteBatch batch;
    Stage menu;
    Texture logo;
    final Cascadia cascadia;
    int CANVAS_HEIGHT,CANVAS_WIDTH;
public void initializeVariable()
{
    CANVAS_HEIGHT = Gdx.graphics.getHeight();
    CANVAS_WIDTH = Gdx.graphics.getWidth();
    logo = new Texture("map.jpg");
    settings=addButton("Settings");
    settings.setPosition(0,0);
    play=addButton("Play");
    play.setPosition(0,settings.getHeight()+10);

    resumeGame=addButton("Resume Game");
    resumeGame.setPosition(0,play.getHeight()*2+20);

    menu.getRoot().setPosition(CANVAS_WIDTH/2 -settings.getWidth()/2,CANVAS_HEIGHT/2);
}
    MenuView(Cascadia cascadia) {
        this.cascadia = cascadia;
        menu = new Stage(new ScreenViewport());
       initializeVariable();
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0.2f, 1);

        cascadia.batch.begin();
      //  cascadia.batch.draw(logo, 100, 100);
      menu.draw();
        cascadia.batch.end();
        if (Gdx.input.isTouched()) {
            cascadia.setScreen(new PlayerNumberView(cascadia));
            dispose();
        }
    }

    public TextButton addButton(String label) {
        Skin mySkin = new Skin(Gdx.files.internal("skin/flat-earth/skin/flat-earth-ui.json"));
        TextButton bt = new TextButton(label, mySkin);
        menu.addActor(bt);
        return bt;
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
