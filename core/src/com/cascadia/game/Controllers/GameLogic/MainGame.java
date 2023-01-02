package com.cascadia.game.Controllers.GameLogic;

import com.cascadia.game.Enum.AnimalsEnum;
import com.cascadia.game.Enum.AreasEnum;
import com.cascadia.game.Enum.ModeEnum;

public class MainGame {
    private Player[] players;
    private Player currentPlayer;
    private ModeEnum mode;
    private int spikes = 25;
    private WildcardList wildcardList;
    private StartcardList startcards;
    private Bag bag;
    private int counter = 0;
    private AreasEnum[] areas;
    private AnimalsEnum[] animals;

    private Combination combination;


    public MainGame(Player[] players, ModeEnum mode) {
        this.players = players;
        this.mode = mode;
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
