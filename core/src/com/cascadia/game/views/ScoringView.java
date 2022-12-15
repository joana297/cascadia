package com.cascadia.game.views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;

import javax.swing.*;

public class ScoringView {
    Cascadia cascadia;

    Stage buttonsStage;
    Stage rulesStage;
    Stage mainBoardStage;
    float boardHeight, boardWidth;
    float boardX, boardY;
    Stage playersBoardStage;
    Stage logoStage;
    Stage scoringstage;

Stage menuStage;
    ScoringView(Cascadia cascadia) {
        this.cascadia = cascadia;
        mainBoardStage = addMainBoardStage();
        scoringstage = addScoringstage();
        logoStage = addLogoStage();
        playersBoardStage = addPlayersBoardStage();
        buttonsStage = addButtonStage();
        rulesStage = addRulesStage('A');
        menuStage=addMenuStage();




    }
    public TextButton addButton(String label, Stage stage) {
        Skin mySkin = new Skin(Gdx.files.internal("skin/flat-earth/skin/flat-earth-ui.json"));
        TextButton bt = new TextButton(label, mySkin);
        stage.addActor(bt);
        return bt;
    }
    public Stage addButtonStage() {
        Stage stage = new Stage(new ScreenViewport());
        TextButton speichernButton = addButton("Speichern", stage);

        TextButton einstellungenButton = addButton("Einstellungen", stage);

        TextButton beendenButton = addButton("Beenden", stage);
        beendenButton.setPosition(0, 0);
        einstellungenButton.setPosition(0, beendenButton.getHeight() + 10);
        speichernButton.setPosition(0, beendenButton.getHeight() + einstellungenButton.getHeight() + 20);
        stage.getRoot().setPosition(boardX+boardWidth+10,boardY+boardHeight+10);
        return stage;
    }

    public Image setModusCard(int width, int height, String name, Character mode,Stage stage) {
        Image img = new Image(new Texture("scoring/ModusA/" + name + mode + "Small.jpg"));
        img.setSize(width, height);
        stage.addActor(img);
        return img;
    }
    public Stage addRulesStage(char modus) {
        Stage stage=new Stage(new ScreenViewport());
        int width = 100;
        int height = 100;
        Image bear = setModusCard(width, height, "bear", modus,stage);
        Image elk = setModusCard(width, height, "elk", modus,stage);
        Image fox = setModusCard(width, height, "fox", modus,stage);
        Image hawk = setModusCard(width, height, "hawk", modus,stage);
        Image salmon = setModusCard(width, height, "salmon", modus,stage);

        bear.setPosition(0, 0);
        elk.setPosition(0, height + 5);
        fox.setPosition(0, (height * 2) + 10);
        hawk.setPosition(0, height * 3 + 15);
        salmon.setPosition(0, height * 4 + 20);
        stage.getRoot().setPosition(boardX + boardWidth + 20, buttonsStage.getRoot().getY() - buttonsStage.getHeight() + 200);
        return stage;
    }

    public Stage addMainBoardStage() {
        Stage stage = new Stage(new ScreenViewport());
        Image map = new Image(new Texture("./map.jpg"));
        boardHeight = 400;
        boardWidth = 700;
        map.setHeight(boardHeight);
        map.setWidth(boardWidth);
        boardX = (cascadia.CANVAS_WIDTH / 2.0f) - (boardWidth / 2);
        boardY = (cascadia.CANVAS_HEIGHT / 2.0f) - (boardHeight / 2);
        stage.getRoot().setPosition(boardX, boardY);
        stage.addActor(map);
        return stage;
    }

    public Stage addPlayersBoardStage() {
        Stage stage = new Stage(new ScreenViewport());

        int logoWidth = (int) ((boardWidth - 20) / 3.0f);
        int logoHeight = 150;
        Image logo = new Image(new Texture("map.jpg"));
        logo.setHeight(logoHeight);
        logo.setWidth(logoWidth);
        stage.addActor(logo);
        logo.setPosition(0, 0);
        Image logo2 = new Image(new Texture("map.jpg"));
        logo2.setHeight(logoHeight);
        logo2.setWidth(logoWidth);
        stage.addActor(logo2);
        logo2.setPosition(logo.getWidth() + 10, 0);
        Image logo3 = new Image(new Texture("map.jpg"));
        logo3.setHeight(logoHeight);
        logo3.setWidth(logoWidth);
        logo3.setPosition(logo.getWidth() * 2 + 20, 0);
        stage.addActor(logo3);

        stage.getRoot().setSize(logoWidth * 3 + 20, logoHeight);

//        playersStageWidth = logoWidth * 3 + 20;
//        playersStageHeight = logoHeight;
        stage.getRoot().setPosition(boardX, boardY - logo.getHeight() - 10);
        return stage;
    }

    public Stage addLogoStage() {
        Stage stage = new Stage(new ScreenViewport());
        Image logo = new Image(new Texture("./cascadiaLogo.jpeg"));

        logo.setHeight(100);
        logo.setWidth(100);
        stage.addActor(logo);
        stage.getRoot().setPosition(scoringstage.getRoot().getX(), scoringstage.getRoot().getY() + boardHeight + 10);
        return stage;
    }

    public Stage addScoringstage() {
        Stage stage = new Stage(new ScreenViewport());
        Image scoringTable = new Image(new Texture("./scoringTable.png"));
        scoringTable.setHeight(boardHeight);
        stage.getRoot().setPosition(boardX - scoringTable.getWidth() - 10, boardY);
        stage.addActor(scoringTable);
        return stage;
    }
    public Stage addMenuStage()
    {
        Stage stage=new Stage(new ScreenViewport());
        Skin mySkin = new Skin(Gdx.files.internal("skin/flat-earth/skin/flat-earth-ui.json"));
        TextButton nextPlayer = new TextButton("NextPlayer", mySkin);
        nextPlayer.setPosition(0, 0);
        stage.addActor(nextPlayer);
        stage.getRoot().setPosition(boardX+boardWidth-nextPlayer.getWidth(),boardY+boardHeight+10);
        return  stage;
    }
}
