package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Controllers.GameLogic.MainGame;
import com.cascadia.game.Views.GameScreen;
import com.cascadia.game.Views.ScoringScreen;

public class GameplayButtonTable extends Table {

    Cascadia cascadia;
    GameScreen gameScreen;
    MainGame mainGame;
    public TextButton undoButton;
    public TextButton removeAnimalsButton;
    public TextButton useSpikeButton;
    public TextButton nextPlayerButton;
    public TextButton scoreButton;


    public GameplayButtonTable(Cascadia cascadia, GameScreen gameScreen) {
        this.cascadia = cascadia;
        this.mainGame = cascadia.getMainGame();
        this.gameScreen = gameScreen;
        createButtons();
    }

    private void createButtons() {

        undoButton = new TextButton("Undo step", gameScreen.getSkin());
        undoButton.setDisabled(true);
        if (!undoButton.isDisabled()) {
            undoButton.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    System.out.println("Undo step Button clicked");
                }
            });
        }
        this.add(undoButton).pad(10);


        removeAnimalsButton = new TextButton("Remove Animals", gameScreen.getSkin());
        removeAnimalsButton.setDisabled(true);
        removeAnimalsButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (!removeAnimalsButton.isDisabled()) {
                    mainGame.getCombination().removeAnimals();
                    gameScreen.combinationTable.getCombination();
                    System.out.println("Remove Animals Button clicked");
                }
            }
        });
        this.add(removeAnimalsButton).pad(10);


        //calls either a function "changeAnimals()" or "selectNoCombination"
        useSpikeButton = new TextButton("Use spike: " + mainGame.getCurrentPlayer().getSpikes(), gameScreen.getSkin());
        useSpikeButton.setDisabled(true);
        useSpikeButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (mainGame.getCurrentPlayer().getSpikes() > 0) {
                    //To Do: function that displays a stage where the player can choose its spike options
                    System.out.println("Spike is used");
                }
            }
        });
        this.add(useSpikeButton).pad(10);


        nextPlayerButton = new TextButton("Next Player", gameScreen.getSkin());
        nextPlayerButton.setDisabled(true);
        nextPlayerButton.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    if (!nextPlayerButton.isDisabled()) {
                        if (mainGame.getRounds() == 1 && mainGame.getCurrentPlayer().getId() == mainGame.getPlayers().length-1) {
                            mainGame.setNextPlayerId();
                            nextPlayerButton.remove();
                            addScoreButton();
                            mainGame.getCombination().refill();
                            gameScreen.update();
                            System.out.println("Keine Runden mehr. Spiel ist vorbei");
                        } else {
                            mainGame.getCurrentPlayer().subRoundsLeft();
                            mainGame.setNextPlayerId();
                            mainGame.getCombination().refill();
                            gameScreen.update();
                            gameScreen.combinationTable.setWildcardIsDisabled(false);
                            nextPlayerButton.setDisabled(false);
                        }
                    }
                }
            });
        this.add(nextPlayerButton).pad(10);
    }

    private void addScoreButton() {
        scoreButton = new TextButton("Score", gameScreen.getSkin());
        scoreButton.setDisabled(true);
        scoreButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                cascadia.setScreen(new ScoringScreen(cascadia));
            }
        });
        this.add(scoreButton).pad(10);
    }

}
