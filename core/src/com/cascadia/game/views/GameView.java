package com.cascadia.game.views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;

public class GameView {
    //Variables
    final Cascadia cascadia;
    Stage buttonsStage = new Stage(new ScreenViewport());
    ;
    //Board Variables
    int boardHeight, boardWidth;
    int boardX, boardY;
    Texture board;
    //Modus Stage variables
    Stage modusStage = new Stage(new ScreenViewport());

    //consctructor
    GameView(Cascadia cascadia) {
        this.cascadia = cascadia;
        board = createBoard();
        buttonsStage.getRoot().setPosition(boardX + boardWidth + 20, cascadia.CANVAS_HEIGHT - 150);
        AddButtons();
        modusStage.getRoot().setPosition(boardX + boardWidth + 20, buttonsStage.getRoot().getY()-buttonsStage.getHeight()+200);
        addModus('A');
    }

    //create the board area
    public Texture createBoard() {
//        Pixmap pixmap = new Pixmap(500, 500, Pixmap.Format.RGB565);
//        pixmap.setColor(Color.BLACK);
        Texture map = new Texture("map.jpg");
        boardHeight = 400;
        boardWidth = 700;
        boardX = (cascadia.CANVAS_WIDTH / 2) - (boardWidth / 2);
        boardY = (cascadia.CANVAS_HEIGHT / 2) - (boardHeight / 2);
        return map;
    }

    public TextButton addButton(String label, Stage stage) {
        Skin mySkin = new Skin(Gdx.files.internal("skin/flat-earth/skin/flat-earth-ui.json"));
        TextButton bt = new TextButton(label, mySkin);
        stage.addActor(bt);
        return bt;
    }

    //setting buttons Stage
    public void AddButtons() {
        TextButton speichernButton = addButton("Speichern", buttonsStage);

        TextButton einstellungenButton = addButton("Einstellungen", buttonsStage);

        TextButton beendenButton = addButton("Beenden", buttonsStage);
        beendenButton.setPosition(0, 0);
        einstellungenButton.setPosition(0, beendenButton.getHeight() + 10);
        speichernButton.setPosition(0, beendenButton.getHeight() + einstellungenButton.getHeight() + 20);
    }

    //Setting modus Stage
    public Image setModusCard(int width, int height, String name, Character mode) {
        Image img = new Image(new Texture("scoring/ModusA/" + name + mode + "Small.jpg"));
        img.setSize(width, height);
        modusStage.addActor(img);
        return img;
    }

    public void addModus(char modus) {


        int width = 100;
        int height = 100;
        Image bear = setModusCard(width, height, "bear", 'A');


        Image elk = setModusCard(width, height, "elk", 'A');

        Image fox = setModusCard(width, height, "fox", 'A');

        Image hawk = setModusCard(width, height, "hawk", 'A');

        Image salmon = setModusCard(width, height, "salmon", 'A');


        bear.setPosition(0, 0);

        elk.setPosition(0, height + 5);

        fox.setPosition(0, (height * 2) + 10);

        hawk.setPosition(0, height * 3 + 15);


        salmon.setPosition(0, height * 4 + 20);


    }
}
