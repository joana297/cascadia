package com.cascadia.game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.utils.ScreenUtils;
import com.cascadia.game.Controllers.GameLogic.MainGame;
import com.cascadia.game.Views.IntroScreen;
import com.cascadia.game.Views.MainMenuScreen;
import com.cascadia.game.Views.MainMenuScreens.SettingsScreen;
import com.cascadia.game.test.Assests;



public class Cascadia extends Game {
    public Music gameMusic;
    public Sound clickSound;
    public boolean musicOn = true;
    public boolean soundOn = true;

    public Assests assests;
    private MainGame mainGame;

    public MainMenuScreen mainMenuScreen;
    public SettingsScreen settingsScreen;
    @Override
    public void create() {
        this.assests = new Assests();
        assests.loadAll();
        assests.getAssetManager().finishLoading();

        mainMenuScreen = new MainMenuScreen(this);
        settingsScreen = new SettingsScreen(this);

        this.setScreen(new IntroScreen(this));
    }

    public void setBackground()
    {
        ScreenUtils.clear(0, 0, 0.2f, 1);
    }

    public void setMainGame(MainGame game) {
        this.mainGame = game;
    }

    public MainGame getMainGame() {
        return mainGame;
    }
}
