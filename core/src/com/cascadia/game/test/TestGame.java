package com.cascadia.game.test;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;

public class TestGame extends Game {
    public static TestGame INSTANCE;
    private int widthScreen, heightScreen;
    private OrthographicCamera orthographicCamera;

    public TestGame() {
        INSTANCE = this;
    }


    @Override
    public void create() {
        this.widthScreen = Gdx.graphics.getWidth();
        this.heightScreen = Gdx.graphics.getHeight();

        this.orthographicCamera = new OrthographicCamera();
        this.orthographicCamera.setToOrtho(false, widthScreen, heightScreen);

        Assests assests = new Assests();
        assests.loadAll();
        assests.getAssetManager().finishLoading();

        setScreen(new TestScreen(assests.getAssetManager(), orthographicCamera));
    }
}
