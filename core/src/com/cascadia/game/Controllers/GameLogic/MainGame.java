package com.cascadia.game.Controllers.GameLogic;

import com.cascadia.game.Cascadia;
import com.cascadia.game.Controllers.Scoring.modeLogic.Scoring;
import com.cascadia.game.Enum.ModeEnum;

public class MainGame {
    //Player infos
    private Player[] players;
    private int idCurrentPlayer = 0;
    private Player currentPlayer;
    private StartcardList startcardList;

    //Combination
    private Combination combination;
    private WildcardList wildcardList;
    private Bag bag;

    //Other infos
    private ModeEnum mode;
    private int rounds = 5;
    private int spikes = 25;


    public MainGame(Cascadia cascadia) {
        this.startcardList = new StartcardList();
        this.wildcardList = new WildcardList();
        this.bag = new Bag(20);

        combination = new Combination(wildcardList, bag);
        //orderPlayers(players);
    }

    public Scoring[] getScoring() {
        Scoring[] scorings = new Scoring[players.length];
        for (int i = 0; i < scorings.length; i++) {
            scorings[i] = new Scoring(players[i], mode);
        }
        return scorings;
    }

    /**
     * creates a new Player-Array of the length "num"
     * @param num
     * @return
     */
    public Player[] createPlayers(int num) {
        players = new Player[num];
        this.currentPlayer = players[0];
        return players;
    }

    /**
     * creates a new Player, id corresponds the position in the Players[]-Array
     * @param id
     * @param name
     * @param startcard
     * @return
     */
    public Player createNewPlayer(int id, String name, Startcard startcard) {
        players[id] = new Player(id, name, startcard, rounds);
        return players[id];
    }


    /**
     * To Do: Fix or delete the function,
     * rearranges the order of the Players (in the Players[]-Array)
     * @param players
     * @return
     */
    private Player[] orderPlayers(Player[] players) {
        int length = players.length;
        Player[] newOrder = new Player[length];
        int i = 0;
        while (length > 0) {
            int index = (int) (Math.random() * length - 1);
            newOrder[i] = players[index];
            i++;
            length--;
        }
        return newOrder;
    }

    /**
     * sets the current Player to the next Player in the Players[]-Array (when last Player then it's set to index 0 again)
     */
    public void setNextPlayerId() {
        if (idCurrentPlayer == players.length - 1) {
            idCurrentPlayer = 0;
            rounds--;
        } else {
            this.idCurrentPlayer++;
        }
    }


    //getter und setter
    public StartcardList getStartcardList() {
        return startcardList;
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

    public Bag getBag() {
        return bag;
    }

    public int getSpikes() {
        return spikes;
    }

    /**
     * increases the amount of spikes by 1
     */
    public void addSpike() {
        this.spikes++;
    }

    /**
     * reduces the amount of spikes by 1
     */
    public void subSpike() {
        if (spikes > 0) {
            this.spikes--;
        }
    }
}
