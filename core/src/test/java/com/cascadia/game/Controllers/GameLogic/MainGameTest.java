package com.cascadia.game.Controllers.GameLogic;

import com.cascadia.game.Cascadia;
import com.cascadia.game.Enum.ModeEnum;
import com.cascadia.game.Views.GameScreen;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainGameTest {

    @Test
    public void demoTestMethod() {
        Cascadia cascadia=new Cascadia();

        GameScreen gameScreen=new GameScreen(cascadia);

        cascadia.players=new Player[3];
        for (int i = 0; i <cascadia.players.length ; i++) {
            cascadia.players[i].id=i;

        }
        cascadia.mode= ModeEnum.A;

        MainGame mainGame=new MainGame(cascadia,gameScreen);

        Combination combination=new Combination(mainGame.wildcardList,mainGame.bag);




    }


}