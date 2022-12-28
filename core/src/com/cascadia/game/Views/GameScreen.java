package com.cascadia.game.Views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameStages.*;

public class GameScreen implements Screen {
    final Cascadia cascadia;

    //parameters needed to centrelize all stages responsivly to the main board
    public int mainBoardHeight;
    public int mainBoardWidth;
    //all the stages of the game are reponsive to the main board:
    // thats why position(x,y) get initialized in MainBoardStage and available for other stages
    public int mainBoardX;
    public int mainBoardY;

    //Stages
    public MainBoardStage mainBoardStage;
    CombinationsStage combinationsStage;
    public MenuStage menuStage;
    RuleCardsStage ruleCardsStage;
    PlayMenuStage playMenuStage;
    PlayersBoardsStage playersBoardsStage;
    CascadiaLogoStage cascadiaLogoStage;

    /**
     * initialiaze stages
     *
     * @param cascadia
     */
    public GameScreen(Cascadia cascadia) {
        this.cascadia = cascadia;
        //Fix size of the mainBoard
        mainBoardHeight = 400;
        mainBoardWidth = 700;
        // getStages
        mainBoardStage = new MainBoardStage(cascadia, this);
        combinationsStage = new CombinationsStage(cascadia, this);
        menuStage = new MenuStage(cascadia, this);
        ruleCardsStage = new RuleCardsStage(cascadia, this);
        playMenuStage = new PlayMenuStage(cascadia, this);
        playersBoardsStage = new PlayersBoardsStage(cascadia, this);
        cascadiaLogoStage = new CascadiaLogoStage(cascadia);
        addEvents();
        addStartCard();
    }

    /**
     * event listner forward to Evend function of element require an action on eventHandle
     */
    public void addEvents() {
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {
                menuStage.addEvent(x, y);
                playMenuStage.addEvent(x, y);
                combinationsStage.addEvent(x, y);
                return true;
            }

            //TODO
            //On typing i (zoom i)
            @Override
            public boolean keyTyped(char character) {

                if (character == 'i') {
                    System.out.println(character);
                    mainBoardStage.mainPlayer.zoomIN();
                }
                return true;
            }
        });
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
        //Player boards
        for (int i = 0; i < cascadia.players.length; i++) {
            if (!cascadia.players[i].isMain)
                cascadia.players[i].board.render();
        }
        cascadiaLogoStage.stage.draw();
        //TODO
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
