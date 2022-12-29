package com.cascadia.game.GameViewClassesRelated;

public class MainGame {
    private Player[] players;
    private Player currentPlayer;
    private Mode mode;
    private int spikes = 25;
    private WildcardList wildcardList;
    //private StartcardList startcards;
    private Bag bag;
    private int counter = 0;
    private Areas[] areas;
    private Animals[] animals;

    private Combination combination;


    public MainGame(Player[] players, Mode mode) {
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
