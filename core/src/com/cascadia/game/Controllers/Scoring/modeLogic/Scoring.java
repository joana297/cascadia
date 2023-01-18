package com.cascadia.game.Controllers.Scoring.modeLogic;

import com.cascadia.game.Controllers.GameLogic.Animal;
import com.cascadia.game.Controllers.GameLogic.Player;
import com.cascadia.game.Controllers.GameLogic.Wildcard;
import com.cascadia.game.Controllers.Scoring.modeLogic.modes.*;
import com.cascadia.game.Controllers.Scoring.modeLogic.modes.ModeALogic.ModeA;
import com.cascadia.game.Controllers.Scoring.modeLogic.modes.ModeBLogic.ModeB;
import com.cascadia.game.Controllers.Scoring.modeLogic.modes.ModeCLogic.ModeC;
import com.cascadia.game.Controllers.Scoring.modeLogic.modes.ModeDLogic.ModeD;
import com.cascadia.game.Controllers.Scoring.modeLogic.wildCards.WildCardScoring;
import com.cascadia.game.Enum.ModeEnum;

public class Scoring {
    Wildcard[][] wildcards;
    Animal[][] animals;
    int spikes;
    int totalScore;
    Mode mode;
    WildCardScoring wildCardScoring;

    public Scoring(Player players, ModeEnum mode) {
        this.wildcards = players.getBoard().getWildcards();
        this.animals = players.getBoard().getAnimals();
        spikes = players.getSpikes();
        switchMode(mode);
        wildCardScoring = new WildCardScoring(wildcards);
        totalScore = getTotalScore();
    }

    private void switchMode(ModeEnum m) {
        switch (m) {

            case A: {
                mode = new ModeA(animals);
                break;
            }
            case B: {
                mode = new ModeB(animals);
                break;
            }
            case C: {
                mode = new ModeC(animals);
                break;
            }
            case D: {
                mode = new ModeD(animals);
                break;
            }
            case EASY: {
                mode = new ModeEasy(animals);
                break;
            }
            default:
                System.out.println("no matching mode");

        }
    }

    public int getBearScore() {
        return mode.getBearScore();
    }

    public int getBuzzardScore() {
        return mode.getBuzzardScore();
    }

    public int getDeerScore() {
        return mode.getDeerScore();
    }

    public int getFoxScore() {
        return mode.getFoxScore();
    }

    public int getSalmonScore() {
        return mode.getSalmonScore();
    }

    public int getTotalAnimalsScore() {
        return getBearScore() + getBuzzardScore() + getDeerScore() + getFoxScore() + getSalmonScore();
    }

    public int getDesertScore() {
        return wildCardScoring.getDesertScore();
    }

    public int getForestScore() {
        return wildCardScoring.getForestScore();
    }

    public int getMountainScore() {
        return wildCardScoring.getMountainScore();
    }

    public int getRiverScore() {
        return wildCardScoring.getRiverScore();
    }

    public int getWetLandScore() {
        return wildCardScoring.getWetLandScore();
    }

    public int getTotalWildCardsScore() {
        return getDesertScore() + getForestScore() + getMountainScore() + getRiverScore() + getWetLandScore();
    }

    public int getTotalScore() {
        return getTotalAnimalsScore() + getTotalWildCardsScore() + spikes;
    }
}
