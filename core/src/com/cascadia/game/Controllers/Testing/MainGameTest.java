package com.cascadia.game.Controllers.Testing;

import com.badlogic.gdx.graphics.Texture;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameScreen;

import static org.junit.jupiter.api.Assertions.*;


class MainGameTest {
    Cascadia cascadia = new Cascadia();


    public Cascadia getCascadia() {
        return cascadia;
    }
    cascadia. cascadiaLogo = new Texture("cascadiaLogo.png");
    cascadia.mode=mode.A
    cascadia.players[0].name="test1";
    cascadia.players[0].id=1;
    cascadia.players[1].name="test2";
    cascadia.players[1].id=2;
    GameScreen gameScreen = new GameScreen(cascadia);

    );



}