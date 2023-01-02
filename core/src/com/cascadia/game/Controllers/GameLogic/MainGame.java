package com.cascadia.game.Controllers.GameLogic;

import com.cascadia.game.Cascadia;
import com.cascadia.game.Enum.AnimalsEnum;
import com.cascadia.game.Enum.AreasEnum;
import com.cascadia.game.Enum.ModeEnum;
import com.cascadia.game.Views.GameScreen;

public class MainGame {
    private Player[] players;
    private Player currentPlayer;
    private ModeEnum mode;
    private Board currentBoard;
    private int spikes = 25;
    private WildcardList wildcardList;
    private StartcardList startcards;
    private Bag bag;
    private int counter = 0;
    private AreasEnum[] areas;
    private AnimalsEnum[] animals;

    private Combination combination;


    public MainGame(Cascadia cascadia, GameScreen gameScreen) {
        this.players = cascadia.players;
        //tODO
        this.mode = cascadia.mode;
        this.currentPlayer=gameScreen.currentPlayer;
        this.currentBoard=gameScreen.currentBoard;
        this.wildcardList = new WildcardList();
        this.startcards = new StartcardList();
        this.bag = new Bag(20);
        this.combination = new Combination(wildcardList, bag);
    }


    public Combination getCombination() {
        return combination;
    }

    public StartcardList getStartcards() {
        return startcards;
    }

    //ToDo: implement missing methods
}
