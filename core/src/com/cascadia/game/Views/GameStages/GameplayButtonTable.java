package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Cell;
import com.badlogic.gdx.scenes.scene2d.ui.HorizontalGroup;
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

    public HorizontalGroup spikeGroup;
    public TextButton changeAnimalsButton;
    public TextButton noCombiButton;


    public GameplayButtonTable(Cascadia cascadia, GameScreen gameScreen) {
        this.cascadia = cascadia;
        this.mainGame = cascadia.getMainGame();
        this.gameScreen = gameScreen;
        createButtons();
    }

    private void createButtons() {
        createUndoButton();
        this.add(undoButton).pad(10);

        createRemoveAnimalsButton();
        this.add(removeAnimalsButton).pad(10);

        createUseSpikeButton();
        this.add(useSpikeButton).pad(10);

        createNextPlayerButton();
        this.add(nextPlayerButton).pad(10);

        this.row();
        this.add();
        this.add(addSpikeButtons()).colspan(3);
    }

    private void createUndoButton() {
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
    }
    private void createRemoveAnimalsButton() {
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
    }
    private void createUseSpikeButton() {
        useSpikeButton = new TextButton("Use spike: " + mainGame.getCurrentPlayer().getSpikes(), gameScreen.getSkin());
        useSpikeButton.setDisabled(true);
        useSpikeButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (mainGame.getCurrentPlayer().getSpikes() > 0 && !useSpikeButton.isDisabled()) {
                    spikeGroup.setVisible(true);
                    //To Do: function that displays a stage where the player can choose its spike options
                    System.out.println("Spike is used");
                }
            }
        });
    }
    private void createNextPlayerButton() {
        nextPlayerButton = new TextButton("Next Player", gameScreen.getSkin());
        nextPlayerButton.setDisabled(true);
        nextPlayerButton.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    if (!nextPlayerButton.isDisabled()) {
                        if (mainGame.getRounds() == 1 && mainGame.getCurrentPlayer().getId() == mainGame.getPlayers().length-1) {
                            mainGame.getCurrentPlayer().subRoundsLeft();
                            mainGame.setNextPlayerId();
                            createScoreButton();
                            Cell cell = gameScreen.gameplayButtonTable.getCell(nextPlayerButton);
                            nextPlayerButton.remove();
                            cell.setActor(scoreButton);
                            mainGame.getCombination().refill();
                            gameScreen.update();
                            useSpikeButton.setText("Use spike: " + mainGame.getCurrentPlayer().getSpikes());
                            System.out.println("Keine Runden mehr. Spiel ist vorbei");
                        } else {
                            mainGame.getCurrentPlayer().subRoundsLeft();
                            mainGame.setNextPlayerId();
                            mainGame.getCombination().refill();
                            gameScreen.update();
                            gameScreen.combinationTable.setWildcardIsDisabled(false);
                            gameScreen.gameplayButtonTable.useSpikeButton.setDisabled(false);
                            useSpikeButton.setText("Use spike: " + mainGame.getCurrentPlayer().getSpikes());
                            nextPlayerButton.setDisabled(true);
                        }
                    }
                }
            });
    }
    private void createScoreButton() {
        scoreButton = new TextButton("Score", gameScreen.getSkin());
        scoreButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                cascadia.setScreen(new ScoringScreen(cascadia, gameScreen));
            }
        });
    }

    private HorizontalGroup addSpikeButtons() {
        spikeGroup = new HorizontalGroup();

        createChangeAnimalsButton();
        spikeGroup.addActor(changeAnimalsButton);

        createNoCombiButton();
        spikeGroup.addActor(noCombiButton);

        spikeGroup.addActor(createCloseButton());

        spikeGroup.space(5);
        spikeGroup.setVisible(false);
        return spikeGroup;
    }
    private TextButton createCloseButton() {
        TextButton closeButton = new TextButton("X", gameScreen.getSkin(), "sub");
        closeButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                spikeGroup.setVisible(false);
            }
        });
        return closeButton;
    }
    private void createNoCombiButton() {
        noCombiButton = new TextButton("Resolve combi", gameScreen.getSkin(), "sub");
        noCombiButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("Resolve combi");
            }
        });
    }
    private void createChangeAnimalsButton() {
        changeAnimalsButton = new TextButton("Change Animals", gameScreen.getSkin(), "sub");
        changeAnimalsButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("Change Animals");
            }
        });
    }
}
