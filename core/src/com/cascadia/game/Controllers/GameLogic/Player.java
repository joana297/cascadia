package com.cascadia.game.Controllers.GameLogic;

public class Player {
    private int id;
    private String name;
    private int spikes = 0;
    private Board board;
    private int roundsLeft;

    public Player(int id, String name, Startcard startcard, int rounds){
        this.id = id;
        this.name = name;
        this.roundsLeft = rounds;
        this.board = new Board(startcard);
    }

    //getter and setter
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getRoundsLeft() {
        return roundsLeft;
    }
    public int getSpikes() {
        return spikes;
    }
    public Board getBoard() {
        return board;
    }


    /**
     * reduces the amount of rounds left by 1, if not 0
     */
    public void subRoundsLeft() {
        if (roundsLeft > 0) {
            this.roundsLeft--;
        }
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

