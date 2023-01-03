package com.cascadia.game.Controllers;

import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameScreen;

public class SaveAGame {
    Cascadia cascadia;
    GameScreen gameScreen;
    public SaveAGame(Cascadia cascadia, GameScreen gameScreen)
    {
        this.cascadia=cascadia;
        this.gameScreen=gameScreen;
        save();
    }
    private void save()
    {}
}
