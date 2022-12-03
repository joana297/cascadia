package com.cascadia.game.views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;

public class PlayerNumberView implements Screen {
 Cascadia cascadia;
 Stage number;
 TextButton pickNumber;
    PlayerNumberView(Cascadia cascadia){

        this.cascadia=cascadia;
        Skin mySkin = new Skin(Gdx.files.internal("skin/flat-earth/skin/flat-earth-ui.json"));
        pickNumber = new TextButton("1", mySkin);
        number=new Stage(new ScreenViewport());
        number.addActor(pickNumber);
        number.getRoot().setPosition(cascadia.CANVAS_WIDTH/2,cascadia.CANVAS_HEIGHT/2);
    }


    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0.2f, 1);

        cascadia.batch.begin();
       // System.out.println("im in player number view");
        number.draw();
        cascadia.batch.end();
    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {

    }
}
