package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.*;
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
    public ImageTextButton useSpikeButton;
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
                    //spike is used
                    if (gameScreen.combinationTable.spikeChangeAnimals) {
                        //Game Logic
                        mainGame.getCombination().setIndexSameAnimals(gameScreen.combinationTable.indexOfAnimalsToChange);
                        mainGame.getCombination().removeAnimals();
                        mainGame.addSpike();
                        mainGame.getCurrentPlayer().subSpike();

                        //Screen Functions
                        gameScreen.combinationTable.getCombination();
                        gameScreen.gameplayButtonTable.spikeGroup.setVisible(false);
                        gameScreen.combinationTable.reset();
                        gameScreen.gameplayButtonTable.useSpikeButton.setText(String.valueOf(mainGame.getCurrentPlayer().getSpikes()));

                    }
                    //spike is not used
                    else {
                        mainGame.getCombination().removeAnimals();
                        gameScreen.combinationTable.getCombination();
                    }
                }
            }
        });
    }
    private void createUseSpikeButton() {
        useSpikeButton = new ImageTextButton(String.valueOf(mainGame.getCurrentPlayer().getSpikes()), gameScreen.getSkin());
        useSpikeButton.add(new Image(new Texture("Scoring/spike.png"))).padLeft(10);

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
                        //if no rounds left change button to "score" and go to ScoringScreen
                        if (mainGame.getRounds() == 1 && mainGame.getCurrentPlayer().getId() == mainGame.getPlayers().length-1) {
                            //Game Logic
                            mainGame.getCurrentPlayer().subRoundsLeft();
                            mainGame.setNextPlayerId();

                            //Screen Functions
                            createScoreButton();
                            Cell cell = gameScreen.gameplayButtonTable.getCell(nextPlayerButton);
                            nextPlayerButton.remove();
                            cell.setActor(scoreButton);
                            mainGame.getCombination().refill();
                            gameScreen.update();
                            useSpikeButton.setText(String.valueOf(mainGame.getCurrentPlayer().getSpikes()));
                        }
                        //if still rounds left set next player to current
                        else {
                            //Game Logic
                            mainGame.getCurrentPlayer().subRoundsLeft();
                            mainGame.setNextPlayerId();
                            mainGame.getCombination().refill();

                            //Screen Functions
                            gameScreen.update();
                            gameScreen.combinationTable.wildcardIsDisabled = false;
                            useSpikeButton.setDisabled(false);
                            useSpikeButton.setText(String.valueOf(mainGame.getCurrentPlayer().getSpikes()));
                            gameScreen.combinationTable.spikeChangeAnimals = false;
                            gameScreen.combinationTable.spikeNoCombi = false;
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

    /**
     * creates the horizontal group with buttons to choose the special spike function, like a spike sub menue
     * @return
     */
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

    /**
     * button to close the spike sub menue
     * @return
     */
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

    /**
     * button to resolve the combination (pick any wildcard and any animal you want)
     */
    private void createNoCombiButton() {
        noCombiButton = new TextButton("Resolve combination", gameScreen.getSkin(), "sub");
        noCombiButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                gameScreen.combinationTable.spikeNoCombi = true;
                gameScreen.combinationTable.spikeChangeAnimals = false;
            }
        });
    }

    /**
     * button to select certain Animals and change them
     */
    private void createChangeAnimalsButton() {
        changeAnimalsButton = new TextButton("Change Animals", gameScreen.getSkin(), "sub");
        changeAnimalsButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                gameScreen.combinationTable.changeAnimals();
            }
        });
    }
}
