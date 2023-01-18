package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Align;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Controllers.GameLogic.*;
import com.cascadia.game.Enum.AnimalsEnum;
import com.cascadia.game.Enum.ModeEnum;


public class RuleCardTable extends Table {

    private MainGame mainGame;
    private ModeEnum mode;


    public RuleCardTable(Cascadia cascadia) {
        mainGame = cascadia.getMainGame();
        mode = mainGame.getMode();
        getRuleCards();
    }

    private void getRuleCards() {

        if (mode == ModeEnum.EASY) {
            this.add(new Image(new Texture("Animal/EasyRuleCardSmall.png"))).align(Align.topLeft).width(180).height(150).pad(5);
        } else {
            for (AnimalsEnum a : AnimalsEnum.values()) {
                this.add(new Image(new Texture("Animal/" + a + "/mode" + mode + "/RuleCardSmall.png"))).width(120).height(100).pad(5);
                this.row();
            }
        }
    }

}
