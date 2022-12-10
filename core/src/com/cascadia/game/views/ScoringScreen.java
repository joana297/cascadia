package com.cascadia.game.views;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.utils.ScreenUtils;
import com.cascadia.game.Cascadia;

public class ScoringScreen implements Screen {
    final Cascadia cascadia;

    ScoringView view;

    ScoringScreen(Cascadia cascadia) {
        this.cascadia = cascadia;
        view = new ScoringView(cascadia);

    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0.2f, 1);
        cascadia.batch.begin();
        view.mainBoardStage.draw();
        view.scoringstage.draw();
        view.logoStage.draw();
        view.playersBoardStage.draw();
        view.buttonsStage.draw();
        view.rulesStage.draw();
        view.menuStage.draw();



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
