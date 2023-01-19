package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Controllers.GameLogic.MainGame;
import com.cascadia.game.Controllers.GameLogic.Player;
import com.cascadia.game.Views.GameScreen;

public class BoardTable extends Table {
    private GameScreen gameScreen;
    private MainGame mainGame;
    private Player[] players;

    //Maps
    private MapTable mainMapTable;
    private MapTable[] otherMapTables;

    //Stacks
    private Stack mainStack;
    private Stack[] otherStacks;

    //Overlays
    private Table mainOverlay;
    public Label currentPlayerName;
    public Label roundsLeft;
    public TextButton rotateButton;
    public TextButton confirmButton;
    public TextButton disposeAnimalButton;

    private Table[] otherOverlays;

    public BoardTable(Cascadia cascadia, GameScreen gameScreen) {
        this.gameScreen = gameScreen;
        this.mainGame = cascadia.getMainGame();
        this.players = mainGame.getPlayers();
        this.clip();


        create();
        addBoardsToTable();
    }

    /**
     * adds all Boards with its Overlays to the BoardTable
     */
    private void addBoardsToTable() {
        this.add(mainStack).width(640).height(400).pad(0,5,0,5);
        this.row();
        this.add(createOtherBoards()).width(640).height(100).pad(20,-5,0,-5);
    }


    /**
     * creates all the visible Boards of the Game with its Maps, Stacks and Overlays
     */
    private void create() {
        mainMapTable = new MapTable(mainGame, gameScreen, mainGame.getCurrentPlayer());
        mainMapTable.setWidth(640);
        mainMapTable.setHeight(400);
        mainMapTable.clip();

        mainOverlay = createMainOverlayTable();
        mainStack = new Stack();

        mainStack.add(mainMapTable);
        mainStack.add(mainOverlay);


        otherMapTables = new MapTable[players.length-1];
        otherOverlays = new Table[players.length-1];
        otherStacks = new Stack[players.length-1];

        int index = 0;
        for (int i = 0; i < players.length; i++) {
            if (players[i] != mainGame.getCurrentPlayer()) {
                otherMapTables[index] = new MapTable(mainGame, gameScreen, players[i]);
                otherMapTables[index].setWidth(200);
                otherMapTables[index].setHeight(100);
                otherMapTables[index].clip();

                otherOverlays[index] = createNameOverlay(players[i].getName());
                otherStacks[index] = new Stack();

                otherStacks[index].add(otherMapTables[index]);
                otherStacks[index].add(otherOverlays[index]);
                index++;
            }
        }
    }

    /**
     * creates the Boards of the not current Players and adds it to the horizontal table on the bottom
     * @return
     */
    private Table createOtherBoards() {
        Table others = new Table();
        for (int i = 0; i < otherStacks.length; i++) {
            others.add(otherStacks[i]).width(200).height(100).pad(0,10,0,10);
        }
        return others;
    }

    /**
     * creates an Overlay just with the Playername
     * @param name
     * @return
     */
    private Table createNameOverlay(String name) {
        Table nameOverlayTable = new Table().align(Align.topLeft);
        nameOverlayTable.add(new Label(name, gameScreen.getSkin(), "button", Color.WHITE)).pad(10);
        return nameOverlayTable;
    }


    /**
     * creates the main Overlay with all the Buttons to adjust the Map
     * @return
     */
    private Table createMainOverlayTable() {
        currentPlayerName = new Label(mainGame.getCurrentPlayer().getName(), gameScreen.getSkin(), "title", Color.WHITE);
        roundsLeft = new Label("Rounds left: " + mainGame.getCurrentPlayer().getRoundsLeft(), gameScreen.getSkin(), "button", Color.WHITE);

        createRotateButton();
        createConfirmButton();
        createDisposeAnimalButton();

        Table mainOverlayTable = new Table().align(Align.topLeft).padLeft(10);
        mainOverlayTable.add(currentPlayerName).left();
        mainOverlayTable.add(roundsLeft).padLeft(20);
        mainOverlayTable.row();
        mainOverlayTable.add(rotateButton).left().padTop(20);
        mainOverlayTable.row();
        mainOverlayTable.add(confirmButton).left().padTop(10);
        mainOverlayTable.row();
        mainOverlayTable.add(disposeAnimalButton).left().padTop(10);
        return mainOverlayTable;
    }

    private void createDisposeAnimalButton() {
        disposeAnimalButton = new TextButton("dispose", gameScreen.getSkin());
        disposeAnimalButton.setVisible(false);
        disposeAnimalButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                //Game Logic
                int animalIndex = gameScreen.boardTable.getMainMapTable().animalIndex;
                mainGame.getBag().addAnimal(mainGame.getCombination().getAnimal(animalIndex));
                
                //Screen Functions
                gameScreen.combinationTable.disposeAnimal(animalIndex);
                animalIndex = -1;
                gameScreen.combinationTable.animalIndex = -1;
                gameScreen.gameplayButtonTable.nextPlayerButton.setDisabled(false);
                disposeAnimalButton.setVisible(false);
            }
        });
    }

    private void createConfirmButton() {
        confirmButton = new TextButton("confirm", gameScreen.getSkin());
        confirmButton.setDisabled(true);
        confirmButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (!confirmButton.isDisabled()) {

                    int wildcardIndex = gameScreen.boardTable.getMainMapTable().wildcardIndex;
                    int animalIndex = gameScreen.boardTable.getMainMapTable().animalIndex;

                    //confirm Wildcard (no spike is used)
                    if (wildcardIndex >= 0 && !gameScreen.combinationTable.spikeNoCombi) {
                        mainMapTable.setWildcardOnBoard();
                    }
                    //confirm Wildcard (spike is used to resolve combination
                    else if (wildcardIndex >= 0 && gameScreen.combinationTable.spikeNoCombi) {
                        mainMapTable.setWildcardOnBoard();
                        gameScreen.combinationTable.animalIsDisabled = false;
                    }
                    //confirm Animal
                    else if (animalIndex >= 0) {
                        mainMapTable.setAnimalOnBoard();
                    }
                }
            }
        });
    }

    private void createRotateButton() {
        rotateButton = new TextButton("rotate", gameScreen.getSkin());
        rotateButton.setDisabled(true);
        rotateButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (!rotateButton.isDisabled()) {
                    mainMapTable.rotate();
                    update();
                }
            }
        });
    }

    public MapTable getMainMapTable() {
        return mainMapTable;
    }

    
    /**
     * gets the current Player with its Board, RoundsLeft, Spikes, etc.
     */
    public void update() {
        for (int i = 0; i < otherMapTables.length; i++) {
            if (otherMapTables[i].getPlayer() == mainGame.getCurrentPlayer()) {
                MapTable tempTable = otherMapTables[i];
                otherMapTables[i] = mainMapTable;
                mainMapTable = tempTable;

                currentPlayerName.setName(mainGame.getCurrentPlayer().getName());
                roundsLeft.setText("Rounds left: " + mainGame.getCurrentPlayer().getRoundsLeft());
                mainOverlay = createMainOverlayTable();

                mainStack.clear();
                mainStack.add(mainMapTable);
                mainStack.add(mainOverlay);

                otherOverlays[i] = createNameOverlay(otherMapTables[i].getPlayer().getName());
                otherStacks[i].clear();
                otherStacks[i].add(otherMapTables[i]);
                otherStacks[i].add(otherOverlays[i]);
            }
        }
    }
}
