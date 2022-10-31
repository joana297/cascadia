package com.cascadia.game;

import com.badlogic.gdx.*;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.*;
import com.badlogic.gdx.scenes.scene2d.Event;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.StretchViewport;

import javax.swing.*;
import java.awt.*;

public class cascadia extends Game {
    Stage modusCardStage;
    Stage buttonStage;
    SpriteBatch batch;
    Texture img;
    int CANVAS_HEIGHT;
    int CANVAS_WIDTH;
    Group modusCard;
    Texture board;
    //Modus
    // Texture
    int boardX, boardY;
    TextButton bt;
    int boardHeight, boardWidth;

    @Override
    public void create() {
        batch = new SpriteBatch();

        img = new Texture("cascadiaLogo.jpeg");
        // board = createPixmapRoundCornerRect(Color.BLACK, 10, 10, 12);
        board = createBoard();
        System.out.println("testtt testst");
        CANVAS_HEIGHT = Gdx.graphics.getHeight();
        CANVAS_WIDTH = Gdx.graphics.getWidth();
        boardHeight = 500;
        boardWidth = 700;
        boardX = (CANVAS_WIDTH / 2) - (boardWidth / 2);
        boardY = (CANVAS_HEIGHT / 2) - (boardHeight / 2);
        modusCard = addModus('A');
        modusCardStage = new Stage(new ScreenViewport());
        modusCardStage.addActor(modusCard);
        Skin mySkin = new Skin(Gdx.files.internal("skin/glassy/skin/glassy-ui.json"));
        bt = new TextButton("testings", mySkin);

        buttonStage = new Stage(new ScreenViewport());

        buttonStage.addActor(bt);


    }

    @Override
    public void render() {
        //RGBA
        //ScreenUtils.clear(0, 0, 0, 1);
        batch.begin();

        batch.draw(img, (CANVAS_WIDTH / 2) - 50, (CANVAS_HEIGHT) - 110, 100, 100);
        batch.draw(board, boardX, boardY, boardWidth, boardHeight);
        modusCardStage.draw();
        buttonStage.draw();

        bt.addListener(new EventListener() {
            @Override
            public boolean handle(Event event) {
                if (event.isStopped()) {
                    System.out.println("skjalh");
                }
                Gdx.input.setInputProcessor(new InputAdapter() {
                    @Override
                    public boolean touchDown(int x, int y, int pointer, int button) {

                        System.out.println("dljkhf");
                        return true; // return true  to indicate the event was handled
                    }
                });
                return false;
            }


        });
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {
                if((x >= bt.getOriginX() && x <= bt.getWidth())&&(y >= CANVAS_HEIGHT-bt.getHeight() && y <= CANVAS_HEIGHT)) System.out.println("Im on Button");
                System.out.println("Button x " + bt.getOriginX() + " X is " + x+" width "+bt.getWidth());
                System.out.println("Button y " + bt.getOriginY() + " Y is " + y+" heigth "+bt.getHeight());
                System.out.println(CANVAS_HEIGHT-bt.getHeight());
                return true; // return true  to indicate the event was handled
            }
        });
        batch.end();

    }

    @Override
    public void dispose() {
        batch.dispose();
        img.dispose();
        modusCardStage.dispose();

    }


    public Texture createBoard() {
        Pixmap pixmap = new Pixmap(500, 500, Pixmap.Format.RGB565);
        pixmap.setColor(Color.BLACK);
        Texture pixmaptex = new Texture(pixmap);
        return pixmaptex;
    }

    public Group addModus(char modus) {
        Group modusImg = new Group();
        int height = 125;
        int width = 125;
        Image bear = new Image(new Texture("bearA.jpg"));
        setSize(bear, width, height);

        Image elk = new Image(new Texture("elkA.jpg"));
        setSize(elk, width, height);
        Image fox = new Image(new Texture("foxA.jpg"));
        setSize(fox, width, height);
        Image hawk = new Image(new Texture("hawkA.jpg"));
        setSize(hawk, width, height);
        Image salmon = new Image(new Texture("salmonA.jpg"));
        setSize(salmon, width, height);

        modusImg.addActor(bear);
        bear.setPosition(0, 0);
        modusImg.addActor(elk);
        elk.setPosition(0, height + 5);
        modusImg.addActor(fox);
        fox.setPosition(0, height * 2 + 5);
        modusImg.addActor(hawk);
        hawk.setPosition(0, height * 3 + 5);

        modusImg.addActor(salmon);
        salmon.setPosition(0, height * 4 + 5);
        modusImg.setPosition(boardX + boardWidth + 20, 10);
        return modusImg;

    }

    public void setSize(Image img, int width, int height) {
        img.setSize(width, height);
    }
}
