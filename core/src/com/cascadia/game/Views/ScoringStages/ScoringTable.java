package com.cascadia.game.Views.ScoringStages;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Controllers.GameLogic.MainGame;
import com.cascadia.game.Controllers.Scoring.modeLogic.Scoring;
import com.cascadia.game.Enum.AnimalsEnum;
import com.cascadia.game.Views.ScoringScreen;

public class ScoringTable extends Table {
    MainGame mainGame;
    ScoringScreen scoringScreen;
    Scoring[] scorings;
    public ScoringTable(Cascadia cascadia, ScoringScreen scoringScreen) {
        this.mainGame = cascadia.getMainGame();
        this.scoringScreen = scoringScreen;
        this.scorings = mainGame.getScoring();
        createTable();
    }

    private void createTable() {
        this.add(new Image(new Texture("Scoring/player.png")));
        for (int i = 0; i < mainGame.getPlayers().length; i++) {
            this.add(new Label(mainGame.getPlayers()[i].getName(), scoringScreen.getSkin(), "button")).pad(10);
        }
        this.row();
        this.add(new Image(new Texture("Scoring/animalBear.png")));
        for (int i = 0; i < mainGame.getPlayers().length; i++) {
            this.add(new Label(String.valueOf(scorings[i].getBearScore()), scoringScreen.getSkin(), "default")).pad(10); //To Do: Scoring-Methoden nach AnimalsEnum
        }
        this.row();
        this.add(new Image(new Texture("Scoring/animalBuzzard.png")));
        for (int i = 0; i < mainGame.getPlayers().length; i++) {
            this.add(new Label(String.valueOf(scorings[i].getBuzzardScore()), scoringScreen.getSkin(), "default")).pad(10); //To Do: Scoring-Methoden nach AnimalsEnum
        }
        this.row();
        this.add(new Image(new Texture("Scoring/animalDeer.png")));
        for (int i = 0; i < mainGame.getPlayers().length; i++) {
            this.add(new Label(String.valueOf(scorings[i].getDeerScore()), scoringScreen.getSkin(), "default")).pad(10); //To Do: Scoring-Methoden nach AnimalsEnum
        }
        this.row();
        this.add(new Image(new Texture("Scoring/animalFox.png")));
        for (int i = 0; i < mainGame.getPlayers().length; i++) {
            this.add(new Label(String.valueOf(scorings[i].getFoxScore()), scoringScreen.getSkin(), "default")).pad(10); //To Do: Scoring-Methoden nach AnimalsEnum
        }
        this.row();
        this.add(new Image(new Texture("Scoring/animalSalmon.png")));
        for (int i = 0; i < mainGame.getPlayers().length; i++) {
            this.add(new Label(String.valueOf(scorings[i].getSalmonScore()), scoringScreen.getSkin(), "default")).pad(10); //To Do: Scoring-Methoden nach AnimalsEnum
        }
        this.row();
        this.add(new Image(new Texture("Scoring/animalTotal.png")));
        for (int i = 0; i < mainGame.getPlayers().length; i++) {
            this.add(new Label(String.valueOf(scorings[i].getTotalAnimalsScore()), scoringScreen.getSkin(), "default")).pad(10); //To Do: Scoring-Methoden nach AnimalsEnum
        }
        this.row();
        this.add(new Image(new Texture("Scoring/wildcardDesert.png")));
        for (int i = 0; i < mainGame.getPlayers().length; i++) {
            this.add(new Label(String.valueOf(scorings[i].getDesertScore()), scoringScreen.getSkin(), "default")).pad(10); //To Do: Scoring-Methoden nach AnimalsEnum
        }
        this.row();
        this.add(new Image(new Texture("Scoring/wildcardForest.png")));
        for (int i = 0; i < mainGame.getPlayers().length; i++) {
            this.add(new Label(String.valueOf(scorings[i].getForestScore()), scoringScreen.getSkin(), "default")).pad(10); //To Do: Scoring-Methoden nach AnimalsEnum
        }
        this.row();
        this.add(new Image(new Texture("Scoring/wildcardMountain.png")));
        for (int i = 0; i < mainGame.getPlayers().length; i++) {
            this.add(new Label(String.valueOf(scorings[i].getMountainScore()), scoringScreen.getSkin(), "default")).pad(10); //To Do: Scoring-Methoden nach AnimalsEnum
        }
        this.row();
        this.add(new Image(new Texture("Scoring/wildcardRiver.png")));
        for (int i = 0; i < mainGame.getPlayers().length; i++) {
            this.add(new Label(String.valueOf(scorings[i].getRiverScore()), scoringScreen.getSkin(), "default")).pad(10); //To Do: Scoring-Methoden nach AnimalsEnum
        }
        this.row();
        this.add(new Image(new Texture("Scoring/wildcardWetland.png")));
        for (int i = 0; i < mainGame.getPlayers().length; i++) {
            this.add(new Label(String.valueOf(scorings[i].getWetLandScore()), scoringScreen.getSkin(), "default")).pad(10); //To Do: Scoring-Methoden nach AnimalsEnum
        }
        this.row();
        this.add(new Image(new Texture("Scoring/wildcardTotal.png")));
        for (int i = 0; i < mainGame.getPlayers().length; i++) {
            this.add(new Label(String.valueOf(scorings[i].getTotalWildCardsScore()), scoringScreen.getSkin(), "default")).pad(10); //To Do: Scoring-Methoden nach AnimalsEnum
        }
        this.row();
        this.add(new Image(new Texture("Scoring/spike.png")));
        for (int i = 0; i < mainGame.getPlayers().length; i++) {
            //this.add(new Label(String.valueOf(scorings[i].getSpikeScore()), scoringScreen.getSkin(), "default")); //To Do: Scoring-Methoden nach AnimalsEnum
            this.add().pad(10);
        }
        this.row();
        this.add(new Image(new Texture("Scoring/total.png")));
        for (int i = 0; i < mainGame.getPlayers().length; i++) {
            this.add(new Label(String.valueOf(scorings[i].getTotalScore()), scoringScreen.getSkin(), "default")).pad(10); //To Do: Scoring-Methoden nach AnimalsEnum
        }
    }
}
