package com.cascadia.game.Views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.utils.ScreenUtils;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameStages.CombinationsStage;
import com.cascadia.game.Views.GameStages.MainBoardStage;
import com.cascadia.game.Views.GameStages.MenuStage;

public class GameScreen implements Screen {
    final Cascadia cascadia;
    public int boardHeight;
    public int boardWidth;
    public int boardX;
    public int boardY;
    MainBoardStage mainBoardStage;
    CombinationsStage combinationsStage;
    MenuStage menuStage;


   // GameView view;
    public void addEvents() {
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {
                cascadia.setScreen(new ScoringScreen(cascadia));

                dispose();
                return true;
            }

        });
    }
    public GameScreen(Cascadia cascadia, char mode) {
        this.cascadia = cascadia;
        cascadia.mode=mode;

       // view = new GameView(cascadia,mode);
        mainBoardStage=new MainBoardStage(cascadia,this);
combinationsStage=new CombinationsStage(cascadia,this);
menuStage=new MenuStage(cascadia,this);
        addEvents();
    }


    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0.2f, 1);
        cascadia.batch.begin();
//        cascadia.batch.draw(view.board, view.boardX, view.boardY, view.boardWidth, view.boardHeight);
//        view.buttonsStage.draw();
//        view.modusStage.draw();
//        view.menuButtonsStage.draw();
//        view.wildCardsStage.draw();
//        view.playersStage.draw();
//        view.logo.draw();
        mainBoardStage.stage.draw();
        combinationsStage.stage.draw();
        menuStage.stage.draw();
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
