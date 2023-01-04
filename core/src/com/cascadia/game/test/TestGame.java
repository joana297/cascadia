package com.cascadia.game.test;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.assets.AssetManager;

public class TestGame extends Game {
    @Override
    public void create() {
        Assests assests = new Assests();
        assests.loadAll();
        assests.getAssetManager().finishLoading();

        setScreen(new TestScreen(assests.getAssetManager()));
    }
}
