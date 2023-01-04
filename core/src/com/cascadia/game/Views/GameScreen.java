package com.cascadia.game.Views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Controllers.GameLogic.MainGame;
import com.cascadia.game.Views.GameStages.*;

public class GameScreen implements Screen {
    final Cascadia cascadia;
    public MainGame mainGame;
    //parameters needed to centrelize all stages responsivly to the main board
    public int boardHeight;
    public int boardWidth;
    public int boardX;
    public int boardY;

    //Stages
    public MainBoardStage mainBoardStage;
    public CombinationsStage combinationsStage;
    public MenuStage menuStage;
    RuleCardsStage ruleCardsStage;
    public PlayMenuStage playMenuStage;
    public PlayersBoardsStage playersBoardsStage;
    CascadiaLogoStage cascadiaLogoStage;


    /**
     * initialiaze stages
     *
     * @param cascadia
     */
    public GameScreen(Cascadia cascadia) {
        this.cascadia = cascadia;
        mainGame = new MainGame(cascadia, this);

        // set main board sizes
        boardHeight = 400;
        boardWidth = 700;

        //Stages
        mainBoardStage = new MainBoardStage(cascadia, this);
        combinationsStage = new CombinationsStage(cascadia, this);
        menuStage = new MenuStage(cascadia, this);
        ruleCardsStage = new RuleCardsStage(cascadia, this);
        playMenuStage = new PlayMenuStage(cascadia, this);
        playersBoardsStage = new PlayersBoardsStage(cascadia, this);
        cascadiaLogoStage = new CascadiaLogoStage(cascadia);
        addEvents();

    }

    public void addEvents() {
        //Only one listner work
        Gdx.input.setInputProcessor(mainBoardStage.mainBoard.boardStage);
//        Gdx.input.setInputProcessor(new InputAdapter() {
//            @Override
//            public boolean touchDown(int x, int y, int pointer, int button) {
//                menuStage.addEvent(x, y);
//                playMenuStage.addEvent(x, y);
//                combinationsStage.addEvent(x, y);
//                return true;
//            }
//
//            @Override
//            public boolean keyTyped(char character) {
//
//                if (character == 'i') {
//                    System.out.println(character);
//                    mainBoardStage.mainPlayer.zoomIN();
//                }
//                return true;
//            }
//
//        });



    }


    @Override
    public void show() {

    }

    /**
     * draw stages
     *
     * @param delta
     */
    @Override
    public void render(float delta) {
        cascadia.setBackground();
         cascadia.batch.begin();


       mainBoardStage.mainPlayer.board.boardRender.render();
        mainBoardStage.boardStage.act();

        combinationsStage.stage.draw();

        menuStage.stage.draw();
        ruleCardsStage.stage.draw();
        playMenuStage.stage.draw();

        for (int i = 0; i < cascadia.players.length; i++) {
            if (!cascadia.players[i].isMain)
                cascadia.players[i].board.boardRender.render();
                 cascadia.players[i].board.boardStage.act();
        }
        cascadiaLogoStage.stage.draw();
        mainBoardStage.mainPlayer.board.camera.update();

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

//        mainBoardStage.tmr.dispose();
//        combinationsStage.stage.dispose();
        //mainBoardStage.map.dispose();
    }
}
