package com.cascadia.game.Views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.test.Assests;

public class IntroScreen extends ScreenAdapter {
    final Cascadia cascadia;
    float introTimeOut = 0;
    private Stage stage;
    private Viewport viewport;
    private AssetManager assetManager;
    private Skin skin;
    private Table mainTable;


    public IntroScreen(Cascadia cascadia) {
        this.cascadia = cascadia;
        this.assetManager = cascadia.assests.getAssetManager();
        skin = assetManager.get(Assests.SKIN);
    }

    @Override
    public void show() {
        viewport = new ExtendViewport(1280, 700);
        stage = new Stage(viewport);
        mainTable = new Table();

        mainTable.setFillParent(true);

        stage.addActor(mainTable);

        //mainTable.setBackground(new TextureRegionDrawable(new Texture("MainImage.jpg")));

        Image img = new Image(new Texture("Logo.jpg"));
        mainTable.add(img).fillX();

    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0.2f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act();
        stage.draw();

        introTimeOut +=Gdx.graphics.getRawDeltaTime();
        if (introTimeOut > 2) {
            cascadia.setScreen(new MainMenuScreen(cascadia));
            dispose();
        }
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height);
    }

}
