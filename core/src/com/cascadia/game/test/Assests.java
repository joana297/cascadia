package com.cascadia.game.test;

import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.assets.loaders.SkinLoader;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;

public class Assests {

    private AssetManager assetManager = new AssetManager();

    public static final AssetDescriptor<Skin> SKIN = new AssetDescriptor<Skin>("skin/flat-earth/skin/flat-earth-ui.json", Skin.class, new SkinLoader.SkinParameter("skin/flat-earth/skin/flat-earth-ui.atlas"));

    public void loadAll() {
        assetManager.load(SKIN);
    }

    public AssetManager getAssetManager() {
        return assetManager;
    }
}
