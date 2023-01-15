package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Controllers.GameLogic.MainGame;
import com.cascadia.game.Views.GameScreen;
import com.cascadia.game.Views.MainMenuScreen;

public class GameplayButtonTable extends Table {

    GameScreen gameScreen;
    MainGame mainGame;
    private int spikes;

    private TextButton nextPlayerButton;


    public GameplayButtonTable(Cascadia cascadia, GameScreen gameScreen) {
        this.gameScreen = gameScreen;
        mainGame = cascadia.getMainGame();
        getSpikes();
        createButtons();
    }

    private void createButtons() {
        TextButton undoButton = new TextButton("Undo step", gameScreen.getSkin());
        undoButton.setDisabled(true);
        if (!undoButton.isDisabled()) {
            undoButton.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    System.out.println("Undo step Button clicked");
                }
            });
        }
        addButton(undoButton);


        TextButton removeAnimalsButton = new TextButton("Remove Animals", gameScreen.getSkin());
        if (mainGame.getCombination().isOverPop()) {
            removeAnimalsButton.setDisabled(false);
            removeAnimalsButton.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    mainGame.getCombination().removeAnimals();
                    gameScreen.combinationTable.getCombination();
                    System.out.println("Remove Animals Button clicked");
                }
            });
        } else {
            removeAnimalsButton.setDisabled(true);
        }
        addButton(removeAnimalsButton);


        TextButton useSpikeButton = new TextButton("Use spike: " + spikes, gameScreen.getSkin());
        if (spikes > 0) {
            useSpikeButton.setDisabled(false);
            useSpikeButton.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    System.out.println("Use spike Button clicked");
                }
            });
        } else {
            useSpikeButton.setDisabled(true);
        }
        addButton(useSpikeButton);


        nextPlayerButton = new TextButton("Next Player", gameScreen.getSkin());
        //nextPlayerButton.setDisabled(true);
        if (!nextPlayerButton.isDisabled()) {
            nextPlayerButton.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    if (!nextPlayerButton.isDisabled()) {
                        mainGame.getCurrentPlayer().subRoundsLeft();
                        mainGame.setNextPlayer();
                        if (mainGame.getRounds() > 0) {
                            mainGame.getCombination().refill();
                            gameScreen.update();

                            //nur zum Testen
                            System.out.println("Next Player Button clicked");
                            System.out.println("Current Player: " + mainGame.getCurrentPlayer().getName());
                        } else {
                            nextPlayerButton.setText("Score");
                            System.out.println("Keine Runden mehr. Spiel ist vorbei");
                        }
                    }
                }
            });
        }
        addButton(nextPlayerButton);
    }

    private void addButton(TextButton button) {
        this.add(button).pad(10);
    }
    public void getSpikes() {
        this.spikes = mainGame.getCurrentPlayer().getSpikes();
    }

    public void disableNextPlayerButton(boolean disabled) {
        nextPlayerButton.setDisabled(disabled);
    }
}
