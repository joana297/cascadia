package com.cascadia.game.Controllers.GameLogic;

import com.badlogic.gdx.maps.tiled.renderers.HexagonalTiledMapRenderer;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameScreen;
import jdk.javadoc.internal.tool.Start;

public class MainGame {

    Cascadia cascadia;
    GameScreen gameScreen;

    public Player[] players;

    //CurrentPlayer
    public int idCurrentPLayer;
    public Player currentPlayer;
    HexagonalTiledMapRenderer currentBoard;

    StartcardList startcardList;

    //Combination
    Combination combination;
    WildcardList wildcardList;
    Bag bag;
    public Wildcard[] currentWildCardCombination;
    public Animal[] currentAnimalCombination;


    public MainGame(Cascadia cascadia, GameScreen gameScreen) {
        this.cascadia = cascadia;
        this.gameScreen = gameScreen;
        this.players = cascadia.players;
        currentPlayer = getCurrentPlayer();
        currentBoard = currentPlayer.board;

        //TODO
        this.startcardList = new StartcardList();
        this.wildcardList = new WildcardList();
        this.bag = new Bag(20);

        combination = new Combination(wildcardList, bag);
        //  addStartCard();
        currentWildCardCombination = new Wildcard[4];
        currentAnimalCombination = new Animal[4];
        changeFourCombination();
    }

    //at the start of the game
    Player getCurrentPlayer() {
        idCurrentPLayer = 0;
        return cascadia.players[0];
    }

    //lunched throw Play Menu events
    public void tierAbgeben() {
    }

    public void undoStep() {
    }

    //TODO
    public void nextPlayer() {

        if (idCurrentPLayer != players.length - 1) {
            idCurrentPLayer++;
        } else {
            idCurrentPLayer = 0;
        }
        currentPlayer = players[idCurrentPLayer];
        currentPlayer.isMain = true;
        currentBoard = currentPlayer.board;
        gameScreen.mainBoardStage.createMainBoard();
        gameScreen.playersBoardsStage.setPlayersBoard();
    }

    public void zapfen() {

        changeThreeCombination(1, 2, 3);
        gameScreen.combinationsStage.update();
        if (currentPlayer.spike >= 1) {

        }
    }

    public Combination getCombination() {
        return combination;
    }

    public void placeWildCardInBoard(Wildcard wildcard, int positionX, int positionY) {
        //click on wildcard
        //wait to be clicked on a cell
    }

    //TODO
    public void changeFourCombination() {
        //all check out has been done in combination
        currentWildCardCombination = combination.wildcards;
        currentAnimalCombination = combination.animals;

    }

    public void changeThreeCombination(int index1, int index2, int index3) {
        currentWildCardCombination[index1] = combination.getWildcard(index2);
        currentWildCardCombination[index2] = combination.getWildcard(index3);
        currentWildCardCombination[index3] = combination.getWildcard(index1);

        boolean test = true;
        while (test) {

            currentAnimalCombination[index1] = combination.bag.getRandomAnimal();
            currentAnimalCombination[index2] = combination.bag.getRandomAnimal();
            currentAnimalCombination[index3] = combination.bag.getRandomAnimal();

            test = hasSameAnimalsInCombination();
        }

    }

    public void changeOneCombination() {
    }

    public void changeWildCardInCombination(int index) {
    }

    public void changeAnimalInCombination(int index) {
    }

    public boolean hasSameAnimalsInCombination() {
        return false;
    }


}
