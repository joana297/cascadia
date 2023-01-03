package com.cascadia.game.Controllers.GameLogic;

import com.badlogic.gdx.maps.tiled.renderers.HexagonalTiledMapRenderer;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Enum.AnimalsEnum;
import com.cascadia.game.Enum.AreasEnum;
import com.cascadia.game.Enum.ModeEnum;
import com.cascadia.game.Views.GameScreen;

public class MainGame {

    Cascadia cascadia;
    GameScreen gameScreen;

    Player[] players;
    public int idCurrentPLayer;
    public Player currentPlayer;
    HexagonalTiledMapRenderer currentBoard;

    Combination combination;
    WildcardList wildcardList;
    Wildcard wildcard;
    Bag bag;
    Animal  animals;


    public MainGame(Cascadia cascadia, GameScreen gameScreen) {
        this.cascadia=cascadia;
        this.gameScreen=gameScreen;
        this.players = cascadia.players;
        currentPlayer=getCurrentPlayer();
        currentBoard=currentPlayer.board;
        //TODO
        this.wildcardList = new WildcardList();
        this.bag = new Bag(20);
        combination=new Combination(wildcardList,bag);
      //  addStartCard();
    }



    //at the start of the game
    Player getCurrentPlayer(){
        idCurrentPLayer=0;
     return cascadia.players[0];
    }
    void addStartCard(){
        for (int i = 0; i < cascadia.players.length; i++) {
            cascadia.players[i].addStartCard();
        }
    }
    //lunched throw Play Menu events
    public void tierAbgeben(){}
    public  void undoStep(){}
    public void nextPlayer(){

        if (idCurrentPLayer!=players.length-1) {
            idCurrentPLayer++;
        }
            else {
            idCurrentPLayer = 0;
        }
            currentPlayer= players[idCurrentPLayer];
            currentPlayer.isMain=true;
            currentBoard=currentPlayer.board;
    }
    public void zapfen(){}
    public Combination getCombination() {
        return combination;
    }
    public void placeWildCardInBoard(Wildcard wildcard,int positionX,int positionY)
    {
        //click on wildcard
        //wait to be click on a cell
    }
}
