package com.cascadia.game.Views;

import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.utils.ScreenUtils;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameStages.*;
import com.cascadia.game.Views.ScoringStages.NextPlayerStage;
import com.cascadia.game.Views.ScoringStages.ScoringTableStage;

public class ScoringScreen implements Screen {
    final Cascadia cascadia;
    GameScreen gameScreen;

    MainBoardStage mainBoardStage;
    MenuStage menuStage;
    PlayersBoardsStage playersBoardsStage;
    RuleCardsStage ruleCardsStage;
    CascadiaLogoStage cascadiaLogoStage;
    NextPlayerStage nextPlayerStage;
    ScoringTableStage scoringTableStage;

    // ScoringView view;

    public ScoringScreen(Cascadia cascadia, GameScreen gameScreen) {
        this.cascadia = cascadia;
        this.gameScreen = gameScreen;

        mainBoardStage = new MainBoardStage(cascadia, gameScreen);
        menuStage = new MenuStage(cascadia, gameScreen);
        playersBoardsStage = new PlayersBoardsStage(cascadia, gameScreen);
        ruleCardsStage = new RuleCardsStage(cascadia, gameScreen);
        cascadiaLogoStage = new CascadiaLogoStage(cascadia);
        nextPlayerStage = new NextPlayerStage(cascadia, gameScreen);
        scoringTableStage=new ScoringTableStage(cascadia,gameScreen);
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0.2f, 1);
        cascadia.batch.begin();


       mainBoardStage.mainPlayer.board.render();
        menuStage.stage.draw();
        ruleCardsStage.stage.draw();
        cascadiaLogoStage.stage.draw();
        nextPlayerStage.stage.draw();
        scoringTableStage.stage.draw();

        for (int i = 0; i < cascadia.players.length ; i++) {
            if(!cascadia.players[i].isMain)
                cascadia.players[i].board.render();
        }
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
