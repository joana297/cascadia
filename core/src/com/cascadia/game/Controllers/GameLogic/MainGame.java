package com.cascadia.game.Controllers.GameLogic;

import com.cascadia.game.Cascadia;
import com.cascadia.game.Enum.ModeEnum;
import com.cascadia.game.Views.GameScreen;

public class MainGame {

    private Cascadia cascadia;
    private Player[] players;

    //CurrentPlayer & Board
    private int idCurrentPlayer = 0;
    private Player currentPlayer;
    private Board currentBoard;
    private StartcardList startcardList;

    //Combination
    private Combination combination;
    private WildcardList wildcardList;
    private Bag bag;

    private ModeEnum mode;
    private int rounds = 2;
    private int spikes = 25;


    public MainGame(Cascadia cascadia) {
        this.cascadia = cascadia;

        this.startcardList = new StartcardList();
        this.wildcardList = new WildcardList();

        //TODO is null

        this.bag = new Bag(20);

        combination = new Combination(wildcardList, bag);

        //orderPlayers(players);
    }

    public Player[] createPlayers(int num) {
        players = new Player[num];
        return players;
    }

    public Player createNewPlayer(int id, String name, Startcard startcard) {
        players[id] = new Player(id, name, startcard);
        return players[id];
    }

    public StartcardList getStartcardList() {
        return startcardList;
    }

    //To Do: fix the function
    private Player[] orderPlayers(Player[] players) {
        int length = players.length;
        Player[] newOrder = new Player[length];
        int i = 0;
        while (length > 0) {
            int index = (int) (Math.random()*length-1);
            newOrder[i] = players[index];
            i++;
            length--;
        }
        return newOrder;
    }

    public void setNextPlayer() {
        if (rounds > 0) {
            if (idCurrentPlayer == players.length-1) {
                idCurrentPlayer = 0;
                rounds--;
            } else {
                this.idCurrentPlayer++;
            }
        }
    }

    public Player getCurrentPlayer() {
        return this.players[this.idCurrentPlayer];
    }

    public Combination getCombination() {
        return combination;
    }



    public void setPlayers(Player[] players) {
        this.players = players;
    }

    public Player[] getPlayers() {
        return players;
    }

    public void setMode(ModeEnum mode) {
        this.mode = mode;
    }

    public ModeEnum getMode() {
        return mode;
    }

    public int getRounds() {
        return rounds;
    }

    public int getSpikes() {
        return spikes;
    }
    public void addSpike() {
        this.spikes++;
    }
    public void subSpike() {
        if (spikes > 0) {
            this.spikes--;
        }
    }
}
