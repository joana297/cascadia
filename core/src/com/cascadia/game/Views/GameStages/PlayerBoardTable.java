package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameScreen;

public class PlayerBoardTable extends Table {

    public PlayerBoardTable(Cascadia cascadia, GameScreen gameScreen) {
        this.add(new Image(new Texture("map.jpg"))).width(200).height(100);

        /*
        for (int i = 0; i < 30; i++) {
            for (int j = 0; j < 30; j++) {
                Stack stack = new Stack();
                stack.add(new Image(new Texture("mapTile.png")));
                this.add(stack).width(54).height(62);
            }
            this.row();
        }
         */

        /*
        //for (int i = 0; i < 30; i++) {
            HorizontalGroup group = new HorizontalGroup().align(1);
            for (int j = 0; j < 30; j++) {
                Stack stack = new Stack();
                stack.add(new Image(new Texture("mapTile.png")));
                group.addActor(stack);
            }
            this.add(group).fillX();
            this.row();
        HorizontalGroup group2 = new HorizontalGroup().align(1);
        for (int j = 0; j < 30; j++) {
            Stack stack = new Stack();
            stack.add(new Image(new Texture("mapTile.png")));
            group2.addActor(stack);
        }
        this.add(group2).fillX();
        this.row();

        //}

         */


        this.clip();
        this.clipBegin(0,0,640,400);
    }

}
