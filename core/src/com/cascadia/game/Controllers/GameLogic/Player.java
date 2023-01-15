package com.cascadia.game.Controllers.GameLogic;

public class Player {
    private int id;
    private String name;
    private int spikes = 0;
    private Board board;
    private int roundsLeft = 20;

    public Player(int id, String name, Startcard startcard){
        this.id = id;
        this.name = name;
        this.board = new Board(startcard);
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }

    public void subRoundsLeft() {
        if (roundsLeft > 0) {
            this.roundsLeft--;
        }
    }
    public int getRoundsLeft() {
        return roundsLeft;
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


    public Board getBoard() {
        return board;
    }
    public void setBoard(Board board) {
        this.board = board;
    }
}

