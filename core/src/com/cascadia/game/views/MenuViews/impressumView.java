package com.cascadia.game.views.MenuViews;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextArea;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;

public class impressumView implements Screen {
    final Cascadia cascadia;
    TextArea impressum;

    Stage stage;
    public impressumView(Cascadia cascadia) {
        this.cascadia=cascadia;
        Skin mySkin = new Skin(Gdx.files.internal("skin/flat-earth/skin/flat-earth-ui.json"));

stage=new Stage(new ScreenViewport());


        impressum=new TextArea("www.kosmos.de ist ein Internetauftritt der Franckh-Kosmos Verlags-GmbH & Co. KG\n" +
                "Franckh-Kosmos Verlags-GmbH & Co. KG\n" +
                "Pfizerstraße 5 - 7\n" +
                "70184 Stuttgart\n" +
                "Tel: 0711/2191-0\n" +
                "Fax: 0711/2191-422\n" +
                "E-Mail: info@kosmos.de",mySkin);
        impressum.setHeight(200);
        impressum.setWidth(200);

        stage.getRoot().setPosition(cascadia.CANVAS_WIDTH / 2 - impressum.getWidth() / 2, cascadia.CANVAS_HEIGHT / 2);
        stage.addActor(impressum);
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0.2f, 1);

        cascadia.batch.begin();
      stage.draw();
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
