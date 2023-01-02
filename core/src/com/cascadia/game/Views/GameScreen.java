package com.cascadia.game.Views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.utils.ScreenUtils;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Controllers.GameLogic.Board;
import com.cascadia.game.Controllers.GameLogic.MainGame;
import com.cascadia.game.Controllers.GameLogic.Player;
import com.cascadia.game.Enum.ModeEnum;

import com.cascadia.game.Views.GameStages.*;

public class GameScreen implements Screen {
    final Cascadia cascadia;

    //parameters needed to centrelize all stages responsivly to the main board
    public int boardHeight;
    public int boardWidth;
    public int boardX;
    public int boardY;

    //Stages
    public MainBoardStage mainBoardStage;
    CombinationsStage combinationsStage;
    public MenuStage menuStage;
    RuleCardsStage ruleCardsStage;
    PlayMenuStage playMenuStage;
    PlayersBoardsStage playersBoardsStage;
    CascadiaLogoStage cascadiaLogoStage;

    public Player currentPlayer;
   public Board currentBoard;

    public void addEvents() {
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {
                menuStage.addEvent(x, y);
                playMenuStage.addEvent(x, y);
                combinationsStage.addEvent(x, y);
                return true;
            }
            @Override
            public boolean keyTyped (char character){

                if(character=='i')
                {
                    System.out.println(character);
                    mainBoardStage.mainPlayer.zoomIN();
                }
                return true;
            }


        });


    }

    /**
     * initialiaze stages
     *
     * @param cascadia
     */
    public GameScreen(Cascadia cascadia) {
        this.cascadia = cascadia;
        MainGame main = new MainGame(cascadia,this);
        // getStages
        boardHeight = 400;
        boardWidth = 700;
        mainBoardStage = new MainBoardStage(cascadia, this);
        combinationsStage = new CombinationsStage(cascadia, this, main.getCombination());
        menuStage = new MenuStage(cascadia, this);
        ruleCardsStage = new RuleCardsStage(cascadia, this);
        playMenuStage = new PlayMenuStage(cascadia, this);
        playersBoardsStage = new PlayersBoardsStage(cascadia, this);
        cascadiaLogoStage = new CascadiaLogoStage(cascadia);
        addEvents();
        addStartCard();
    }

    void addStartCard() {
        for (int i = 0; i < cascadia.players.length; i++) {
            cascadia.players[i].addStartCard();
        }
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

        mainBoardStage.mainPlayer.board.render();

        combinationsStage.stage.draw();
        menuStage.stage.draw();
        ruleCardsStage.stage.draw();
        playMenuStage.stage.draw();

        for (int i = 0; i < cascadia.players.length; i++) {
            if (!cascadia.players[i].isMain)
                cascadia.players[i].board.render();
        }
        cascadiaLogoStage.stage.draw();
mainBoardStage.mainPlayer.camera.update();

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
        mainBoardStage.tmr.dispose();
        //mainBoardStage.map.dispose();
    }
}
