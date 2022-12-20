package com.cascadia.game.Views;

import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.utils.ScreenUtils;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameStages.MainBoardStage;
import com.cascadia.game.Views.GameStages.MenuStage;
import com.cascadia.game.Views.GameStages.PlayersBoardsStage;
import com.cascadia.game.Views.GameStages.RuleCardsStage;

public class ScoringScreen implements Screen {
    final Cascadia cascadia;
    MainBoardStage mainBoardStage;
    MenuStage menuStage;
    PlayersBoardsStage playersBoardsStage;
    RuleCardsStage ruleCardsStage;
    GameScreen gameScreen;
    ScoringView view;

    public ScoringScreen(Cascadia cascadia) {
        this.cascadia = cascadia;
        view=new ScoringView(cascadia);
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
