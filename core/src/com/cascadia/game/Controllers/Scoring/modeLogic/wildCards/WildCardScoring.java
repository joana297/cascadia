package com.cascadia.game.Controllers.Scoring.modeLogic.wildCards;

import com.cascadia.game.Controllers.GameLogic.MainGame;
import com.cascadia.game.Controllers.GameLogic.Wildcard;

public  class WildCardScoring {
    private int score=0;
    public Wildcard[][] wildcards;
     public WildCardScoring(Wildcard[][] wildcards)
    {
        this.wildcards=wildcards;
    }
    public int getDesertScore()
    {
        DessertScore dessertScore=new DessertScore(wildcards);
        return dessertScore.score;
    }
    public int getForestScore()
    {
        ForestScore forestScore=new ForestScore(wildcards);
        return forestScore.score;
    }
    public int getMountainScore()
    {
        MountainScore mountainScore=new MountainScore(wildcards);
        return mountainScore.score;
    }
    public int getRiverScore()
    {
        RiverScore riverScore=new RiverScore(wildcards);
        return riverScore.score;
    }
    public int getWetLandScore()
    {
        WetLandScore wetLandScore=new WetLandScore(wildcards);
        return wetLandScore.score;
    }

}
