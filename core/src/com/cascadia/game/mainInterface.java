package com.cascadia.game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public class mainInterface extends Game {
    Stage main;
    Stage modusCardStage;
    Stage buttonStage;
    SpriteBatch batch;
    Image img;
    int CANVAS_HEIGHT;
    int CANVAS_WIDTH;
    Group modusCard;
    Texture board;
    //Modus
    // Texture
    int boardX, boardY;

    int boardHeight, boardWidth;
    @Override
    public void create() {
        batch = new SpriteBatch();

        img = new Image(new Texture("cascadiaLogo.jpeg"));
        // board = createPixmapRoundCornerRect(Color.BLACK, 10, 10, 12);
        board = createBoard();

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
        TextButton bt=new TextButton("testing",mySkin);
        buttonStage = new Stage(new ScreenViewport());
        buttonStage.addActor(bt);
        main = new Stage(new ScreenViewport());

        img.setSize(100,100);
        img.setPosition((CANVAS_WIDTH / 2) - 50, (CANVAS_HEIGHT) - 110);




    }

    @Override
    public void render() {

    }

    public Texture createBoard() {

        Pixmap pixmap = new Pixmap(boardWidth,boardHeight, Pixmap.Format.RGB565);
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
