package com.cascadia.game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextArea;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.ScreenUtils;
import com.cascadia.game.Controllers.GameLogic.Player;
import com.cascadia.game.Enum.ModeEnum;
import com.cascadia.game.Views.IntroScreen;


public class Cascadia extends Game {
    public SpriteBatch batch;


    public static int CANVAS_HEIGHT, CANVAS_WIDTH;
    public Skin skin ;

    public Player[] players;
    public ModeEnum mode;
    public Texture cascadiaLogo;

    public Music gameMusic;
    public Sound clickSound;

    /**
     * Initialize Global Variables
     * go To introduction Screen
     */
    @Override
    public void create() {

        CANVAS_HEIGHT = Gdx.graphics.getHeight();
        CANVAS_WIDTH = Gdx.graphics.getWidth();
        batch = new SpriteBatch();
        cascadiaLogo=new Texture("cascadiaLogo.png");
        this.setScreen(new IntroScreen(this));
        skin = new Skin(Gdx.files.internal("skin/flat-earth/skin/flat-earth-ui.json"));

    }
    /**
     *
     * @param label Text displayed in the view
     * @param stage TextButton is attached to stage
     * @return TextButton
     */
    public TextButton createButton(String label, Stage stage) {
        TextButton textButton = new TextButton(label, skin);
        stage.addActor(textButton);
        return textButton;
    }
    public TextArea createTextArea(String label,Stage stage) {
        TextArea textArea = new TextArea(label, skin);
        stage.addActor(textArea);
        return textArea;
    }
    public void setBackground()
    {
        ScreenUtils.clear(0, 0, 0.2f, 1);
    }
    @Override
    public void render() {
        super.render();
    }

    @Override
    public void dispose() {
        batch.dispose();
    }


    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
    }

    @Override
    public void pause() {
        super.pause();
    }

    @Override
    public void resume() {
        super.resume();
    }




}
