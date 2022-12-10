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
import com.cascadia.game.GameViewClassesRelated.Player;

public class GameView {
    //Variables
    final Cascadia cascadia;
    char mode;
    Player players[];
    Stage buttonsStage = new Stage(new ScreenViewport());
    Stage menuButtonsStage;
    int menuButtonsHeight, getMenuButtonsWidth;
    //Board Variables
    int boardHeight, boardWidth;
    int boardX, boardY;
    Texture board;
    //Modus Stage variables
    Stage modusStage ;
    Stage wildCardsStage;
    int wildCardsStageHeight, getWildCardsStageWidth;
    Stage playersStage;
    int playersStageHeight, playersStageWidth;
    Stage logo;

    //consctructor
    GameView(Cascadia cascadia, char mode, Player players[]) {
        this.cascadia = cascadia;
        this.mode=mode;
        if(Character.isWhitespace(this.mode)) {
          this.mode='A';
        }

        this.players=players;
        board = createBoard();
        buttonsStage.getRoot().setPosition(boardX + boardWidth + 20, cascadia.CANVAS_HEIGHT - 150);
        AddButtons();
        modusStage=addModus(mode);

        menuButtonsStage = menuButton();
        wildCardsStage = wildCards();
        playersStage = playersBoard();
        logo = logoStage();
    }

    //create the board area
    public Texture createBoard() {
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
    public Image setModusCard(int width, int height, String name, Character mode,Stage stage) {
        Image img = new Image(new Texture("scoring/ModusA/" + name + mode + "Small.jpg"));
        img.setSize(width, height);
        stage.addActor(img);
        return img;
    }

    public Stage addModus(char modus) {
        Stage stage=new Stage(new ScreenViewport());
        int width = 100;
        int height = (boardHeight) / 4;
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

    public Stage menuButton() {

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
        menuButtonsHeight = (int) tierAbgeben.getHeight();
        return spielButtonStage;
    }

    public Stage wildCards() {
        Stage stage = new Stage(new ScreenViewport());


        int logoHeight = (boardHeight - 30) / 4;
        int logoWidth = 150;
        Image logo = new Image(new Texture("map.jpg"));
        logo.setHeight(logoHeight);
        logo.setWidth(logoWidth);
        stage.addActor(logo);
        logo.setPosition(0, 0);
        Image logo2 = new Image(new Texture("map.jpg"));
        logo2.setHeight(logoHeight);
        logo2.setWidth(logoWidth);
        stage.addActor(logo2);
        logo2.setPosition(0, logoHeight + 10);
        Image logo3 = new Image(new Texture("map.jpg"));
        logo3.setHeight(logoHeight);
        logo3.setWidth(logoWidth);
        logo3.setPosition(0, logoHeight * 2 + 20);
        stage.addActor(logo3);
        Image logo4 = new Image(new Texture("map.jpg"));
        logo4.setHeight(logoHeight);
        logo4.setWidth(logoWidth);
        logo4.setPosition(0, logoHeight * 3 + 30);
        stage.addActor(logo4);
        wildCardsStageHeight = logoHeight * 4 + 30;
        getWildCardsStageWidth = logoWidth;
        stage.getRoot().setPosition(boardX - logo.getWidth() - 10, boardY);
        return stage;
    }

    public Stage playersBoard() {
        Stage stage = new Stage(new ScreenViewport());

        int logoWidth = (boardWidth - 20) / 3;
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

        playersStageWidth = logoWidth * 3 + 20;
        playersStageHeight = logoHeight;
        stage.getRoot().setPosition(boardX, boardY - logo.getHeight() - 10);
        return stage;

    }

    public Stage logoStage() {
        Stage stage = new Stage(new ScreenViewport());
        Image logo = new Image(new Texture("cascadiaLogo.jpeg"));
        logo.setWidth(100);
        logo.setHeight(100);
        stage.addActor(logo);
        stage.getRoot().setPosition(wildCardsStage.getRoot().getX(), wildCardsStage.getRoot().getY() + wildCardsStageHeight + 10 + menuButtonsHeight);
        return stage;

    }
}
