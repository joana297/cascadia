package com.cascadia.game.Controllers.Scoring.modeLogic;

import com.cascadia.game.Controllers.GameLogic.Animal;
import com.cascadia.game.Controllers.GameLogic.Player;
import com.cascadia.game.Controllers.GameLogic.Wildcard;

public class Scoring {
    Wildcard[][] wildcards;
    Animal[][] animals;
    int spikes;
    int totalScore;
    public Scoring(Player players)
    {
        this.wildcards= players.getBoard().getWildcards();
        this.animals=players.getBoard().getAnimals();
        spikes=players.getSpikes();
        totalScore=getTotalScore();

    }

    public int getBearScore()
    {
        return 0;
    }
    public int getBuzzardScore()
    {
        return 0;
    }
    public int getDeerScore()
    {
        return 0;
    }
    public int getFoxScore()
    {
        return 0;
    }
    public int getSalmonScore()
    {
        return 0;
    }
    public int getTotalAnimalsScore(){
        return getBearScore()+getBuzzardScore()+getDeerScore()+getFoxScore()+getSalmonScore();
    }

    public int getDesertScore()
    {
        return 0;
    }
    public int getForestScore()
    {
        return 0;
    }
    public int getMountainScore()
    {
        return 0;
    }
    public int getRiverScore()
    {
        return 0;
    }
    public int getWetLandScore()
    {
        return 0;
    }
    public int getTotalWildCardsScore(){
        return getDesertScore()+getForestScore()+getMountainScore()+getRiverScore()+getWetLandScore();
    }

    public int getTotalScore(){
        return getTotalAnimalsScore()+getTotalWildCardsScore();
    }
}
