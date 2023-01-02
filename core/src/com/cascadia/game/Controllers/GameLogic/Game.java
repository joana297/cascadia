package com.cascadia.game.Controllers.GameLogic;

import com.cascadia.game.Enum.AnimalsEnum;
import com.cascadia.game.Enum.AreasEnum;
import com.cascadia.game.Enum.ModeEnum;

public class Game {
    private Player[] players;
    private Player currentPlayer;
    private ModeEnum mode;
    private int spikes = 25;
    private WildcardList wildcardList;
    //private StartcardList startcards;
    private Bag bag;
    private int counter = 0;
    private AreasEnum[] areas;
    private AnimalsEnum[] animals;

    private Combination combination;


    public Game(Player[] players, ModeEnum mode) {
        this.players = players;
        this.mode = mode;
        this.wildcardList = new WildcardList();
        wildcardList.sort();
        this.bag = new Bag(20);
        //combination = new Combination(wildcards, bag);
        //combination = new Combination(wildcardList, bag);
    }

    //ToDo: implement missing methods
}
