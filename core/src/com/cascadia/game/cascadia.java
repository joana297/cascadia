package com.cascadia.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.*;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.StretchViewport;

import javax.swing.*;
import java.awt.*;

public class cascadia extends Game {
    Stage stage;
    SpriteBatch batch;
    Texture img;
    int CANVAS_HEIGHT;
    int CANVAS_WIDTH;
    Group modusCard;
    Texture board;
    //Modus
    // Texture
    int boardX, boardY;


    @Override
    public void create() {
        batch = new SpriteBatch();

        img = new Texture("cascadiaLogo.jpeg");
        // board = createPixmapRoundCornerRect(Color.BLACK, 10, 10, 12);
        board = createBoard();

        CANVAS_HEIGHT = Gdx.graphics.getHeight();
        CANVAS_WIDTH = Gdx.graphics.getWidth();
        boardX = (CANVAS_WIDTH / 2) - 250;
        boardY = (CANVAS_HEIGHT / 2) - 250;
        modusCard = addModus('A');
        stage = new Stage(new ScreenViewport());
        stage.addActor(modusCard);
    }

    @Override
    public void render() {
        //RGBA
        //ScreenUtils.clear(0, 0, 0, 1);
        batch.begin();

       // batch.draw(img, (CANVAS_WIDTH / 2) - 250, (CANVAS_HEIGHT / 2) - 250, 500, 500);
         batch.draw(img, (CANVAS_WIDTH / 2) - 50, (CANVAS_HEIGHT) - 110, 100, 100);
         batch.draw(board, boardX, boardY, 500, 500);
        stage.draw();

        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        img.dispose();
        stage.dispose();

    }

    public static Texture createPixmapRoundCornerRect(Color color, int width,
                                                      int height, int radius) {
        //Pixmap pixmap = new Pixmap(width, height, Pixmap.Format.RGBA8888);
        Pixmap pixmap = new Pixmap(width, height, Pixmap.Format.RGB565);
        pixmap.setColor(color);

        pixmap.fillCircle(radius, radius, radius);
        pixmap.fillCircle(width - radius, radius, radius);
        pixmap.fillCircle(width - radius, height - radius, radius);
        pixmap.fillCircle(radius, height - radius, radius);

        pixmap.fillRectangle(0, radius, width, height - (radius * 2));

        pixmap.fillRectangle(radius, 0, width - (radius * 2), height);
        Texture pixmaptex = new Texture(pixmap);
        pixmap.dispose();
        return pixmaptex;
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
        elk.setPosition(0, height+5);
        modusImg.addActor(fox);
        fox.setPosition(0, height*2+5);
        modusImg.addActor(hawk);
        hawk.setPosition(0, height*3+5);

        modusImg.addActor(salmon);
        salmon.setPosition(0, height*4+5);
        modusImg.setPosition(boardX+520, 10 );
        return modusImg;

    }

    public void setSize(Image img, int width, int height) {
        img.setSize(width, height);
    }
}
