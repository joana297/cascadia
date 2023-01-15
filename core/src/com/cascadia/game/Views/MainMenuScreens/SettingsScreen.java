package com.cascadia.game.Views.MainMenuScreens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.MainMenuScreen;
import com.cascadia.game.test.Assests;

public class SettingsScreen extends ScreenAdapter {
    final Cascadia cascadia;
    private Stage stage;
    private Viewport viewport;
    private AssetManager assetManager;
    private Skin skin;
    private Table mainTable;
    private Label headlineLabel;

    public SettingsScreen(Cascadia cascadia) {
        this.cascadia = cascadia;
        this.assetManager = cascadia.assests.getAssetManager();
        skin = assetManager.get(Assests.SKIN);

        String headline = "SETTINGS";
        headlineLabel = new Label(headline, skin, "title");
    }
    @Override
    public void show() {
        viewport = new ExtendViewport(1280, 700);
        stage = new Stage(viewport);
        Gdx.input.setInputProcessor(stage);

        mainTable = new Table(skin);
        mainTable.setFillParent(true);
        stage.addActor(mainTable);

        mainTable.add(headlineLabel).padBottom(10);
        mainTable.row();

        addSoundCheckBox();

        addMusicCheckBox();

        addBackButton("Back").addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                cascadia.setScreen(cascadia.mainMenuScreen);
            }
        });
    }

    private TextButton addBackButton(String name) {
        TextButton button = new TextButton(name, skin);
        mainTable.add(button).width(100).padTop(50);
        mainTable.row();
        return button;
    }

    private CheckBox addSoundCheckBox() {
        CheckBox checkBox = new CheckBox("Sound", skin);
        checkBox.setChecked(cascadia.soundOn);

        checkBox.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (!checkBox.isChecked()){
                    cascadia.soundOn=false;
                    System.out.println(cascadia.soundOn);
                }
                if(checkBox.isChecked()){
                    cascadia.soundOn=true;
                    System.out.println(cascadia.soundOn);
                }
            }
        });
        System.out.println(cascadia.soundOn);
        mainTable.add(checkBox);
        mainTable.row();
        return checkBox;
    }

    private CheckBox addMusicCheckBox() {
        CheckBox checkBox = new CheckBox("Music", skin);
        checkBox.setChecked(cascadia.musicOn);

        checkBox.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (!checkBox.isChecked()){
                    cascadia.musicOn=false;
                    System.out.println(cascadia.musicOn);
                }
                 if(checkBox.isChecked()){
                    cascadia.musicOn= true;
                    System.out.println(cascadia.musicOn);
                }
            }
        });

        System.out.println(cascadia.musicOn);
        mainTable.add(checkBox);
        mainTable.row();
        return checkBox;
    }


    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0.2f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act();
        stage.draw();

    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height);
    }
}
