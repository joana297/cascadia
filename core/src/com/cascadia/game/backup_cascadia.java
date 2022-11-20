
package com.cascadia.game;

import com.badlogic.gdx.*;

import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.*;

import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;

import com.badlogic.gdx.utils.viewport.ScreenViewport;

import java.awt.image.ImageProducer;


public class backup_cascadia extends Game {
    Stage modusCardStage;
    Stage buttonStage;
    SpriteBatch batch;
    Texture img;
    int CANVAS_HEIGHT;
    int CANVAS_WIDTH;
    Group modusCard;
    Texture board;

    int boardX, boardY;
    TextButton bt;
    int boardHeight, boardWidth;

    //modus get smaller picture

    Stage spielButtonStage;

    //TODO
    // viewport
    //resize
    @Override
    public void create() {
        batch = new SpriteBatch();

        img = new Texture("cascadiaLogo.jpeg");


        CANVAS_HEIGHT = Gdx.graphics.getHeight();
        CANVAS_WIDTH = Gdx.graphics.getWidth();
        board = createBoard();


        //buttonStage.getViewport().update(boardX+boardWidth+10,10, false);
        buttonStage = new Stage(new ScreenViewport());
        buttonStage.getRoot().setSize(100, 100);
        buttonStage.getRoot().setPosition(boardX + boardWidth + 20, CANVAS_HEIGHT - 150);
        AddModusCard();
        AddButtons();

        spielButtonStage = spielButton();
    }

    @Override
    public void render() {

        batch.begin();


        batch.draw(img, (CANVAS_WIDTH / 2) - 50, (CANVAS_HEIGHT) - 110, 100, 100);
        batch.draw(board, boardX, boardY, boardWidth, boardHeight);
        modusCardStage.draw();
        buttonStage.draw();

        spielButtonStage.draw();
        batch.end();

    }

    @Override
    public void dispose() {
        batch.dispose();
        img.dispose();
        modusCardStage.dispose();
        buttonStage.dispose();
        spielButtonStage.dispose();

    }

    public void AddButtonEvent() {
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {
                if ((x >= bt.getOriginX() && x <= bt.getWidth()) && (y >= CANVAS_HEIGHT - bt.getHeight() && y <= CANVAS_HEIGHT))
                    System.out.println("Im on Button");

                return true;
            }
        });
    }

    public void AddButtons() {
        TextButton speichernButton = addButton("Speichern");

        TextButton einstellungenButton = addButton("Einstellungen");

        TextButton beendenButton = addButton("Beenden");
        beendenButton.setPosition(0, 0);
        einstellungenButton.setPosition(0, beendenButton.getHeight() + 10);
        speichernButton.setPosition(0, beendenButton.getHeight() + einstellungenButton.getHeight() + 20);
    }

    public TextButton addButton(String label) {
        Skin mySkin = new Skin(Gdx.files.internal("skin/flat-earth/skin/flat-earth-ui.json"));
        TextButton bt = new TextButton(label, mySkin);
        buttonStage.addActor(bt);
        return bt;
    }

    public void AddButton() {
        Skin mySkin = new Skin(Gdx.files.internal("skin/flat-earth/skin/flat-earth-ui.json"));
        bt = new TextButton("testings", mySkin);

        buttonStage.addActor(bt);
    }

    public void AddModusCard() {

        modusCard = addModus('A');
        modusCardStage = new Stage(new ScreenViewport());
        //boardX + boardWidth + 20, buttonStage.getRoot().getY()+buttonStage.getHeight()+10

        modusCardStage.addActor(modusCard);
        modusCardStage.getRoot().setPosition(boardX + boardWidth + 20, buttonStage.getRoot().getY() - buttonStage.getHeight() + 200);
    }

    public Texture createBoard() {
//        Pixmap pixmap = new Pixmap(500, 500, Pixmap.Format.RGB565);
//        pixmap.setColor(Color.BLACK);
        Texture map = new Texture("map.jpg");
        boardHeight = 400;
        boardWidth = 700;
        boardX = (CANVAS_WIDTH / 2) - (boardWidth / 2);
        boardY = (CANVAS_HEIGHT / 2) - (boardHeight / 2);
        return map;
    }

    //TODO create the next players board
    public Stage createBoardStage() {
        Stage st = new Stage();

        return st;
    }

    public Group addModus(char modus) {
        Group modusImg = new Group();
        int height = 100;
        int width = 100;
        Image bear = new Image(new Texture("scoring/ModusA/bearASmall.jpg"));
        setSize(bear, width, height);

        Image elk = new Image(new Texture("scoring/ModusA/elkASmall.jpg"));
        setSize(elk, width, height);
        Image fox = new Image(new Texture("scoring/ModusA/foxASmall.jpg"));
        setSize(fox, width, height);
        Image hawk = new Image(new Texture("scoring/ModusA/hawkASmall.jpg"));
        setSize(hawk, width, height);
        Image salmon = new Image(new Texture("scoring/ModusA/salmonASmall.jpg"));
        setSize(salmon, width, height);

        modusImg.addActor(bear);
        bear.setPosition(0, 0);
        modusImg.addActor(elk);
        elk.setPosition(0, height + 5);
        modusImg.addActor(fox);
        fox.setPosition(0, (height * 2) + 10);
        modusImg.addActor(hawk);
        hawk.setPosition(0, height * 3 + 15);

        modusImg.addActor(salmon);
        salmon.setPosition(0, height * 4 + 20);
        modusImg.setPosition(0, 0);
        return modusImg;

    }

    public void setSize(Image img, int width, int height) {
        img.setSize(width, height);
    }

    public Stage spielButton() {

        Stage spielButtonStage = new Stage(new ScreenViewport());
        spielButtonStage.getRoot().setSize(100, 100);
        spielButtonStage.getRoot().setPosition(boardX, boardY + boardHeight + 10);

        Skin mySkin = new Skin(Gdx.files.internal("skin/flat-earth/skin/flat-earth-ui.json"));

        TextButton tierAbgeben = new TextButton("Tier abgeben", mySkin);
        tierAbgeben.setPosition(0, 0);
        TextButton undoStep = new TextButton("Undo Step", mySkin);
        undoStep.setPosition(tierAbgeben.getWidth() + 10, 0);
        TextButton zapfen = new TextButton("Zapfen: 20", mySkin);
        zapfen.setPosition(tierAbgeben.getWidth() * 2 + 20, 0);
        TextButton nextPlayer = new TextButton("Next Player", mySkin);
        nextPlayer.setPosition(tierAbgeben.getWidth() * 3 + 30, 0);
        spielButtonStage.addActor(tierAbgeben);
        spielButtonStage.addActor(undoStep);
        spielButtonStage.addActor(zapfen);
        spielButtonStage.addActor(nextPlayer);
        return spielButtonStage;
    }
}

