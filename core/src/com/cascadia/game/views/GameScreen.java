package com.cascadia.game.views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.ScreenUtils;
import com.cascadia.game.Cascadia;
import com.cascadia.game.GameViewClassesRelated.Animal;
import com.cascadia.game.GameViewClassesRelated.Board;
import com.cascadia.game.GameViewClassesRelated.Player;
import com.cascadia.game.GameViewClassesRelated.WildCard;

public class GameScreen implements Screen {
    final Cascadia cascadia;
    Board mainBoard;
    Board[] boards = new Board[3];
    Player[] players = new Player[4];
    int rounds;
    WildCard[] wildCards = new WildCard[4];
    Animal[] animals = new Animal[4];
    int spike;
    //rules:Rule[5]
GameView view;
    GameScreen(Cascadia cascadia) {
        this.cascadia = cascadia;
        view=new GameView(cascadia);
    }



    private Player getPlayers() {
        return null;
    }

    //getMode():mode
    private boolean checkPop() {
        return true;
    }

    private void changeAnimals(Animal[] a) {
        a = new Animal[4];
    }

    private void setupTiles() {

    }

    public Player getCurrentPlayer() {
        return null;
    }

    private void switchBoards() {
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0.2f, 1);
        cascadia.batch.begin();
        cascadia.batch.draw(view.board,view.boardX, view.boardY, view.boardWidth,view. boardHeight);
        view.buttonsStage.draw();
        view.modusStage.draw();
        view.menuButtonsStage.draw();
        view.wildCardsStage.draw();
        view.playersStage.draw();
        view.logo.draw();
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
