package com.cascadia.game.Views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Controllers.GameLogic.MainGame;
import com.cascadia.game.Controllers.GameLogic.Player;
import com.cascadia.game.Controllers.Scoring.modeLogic.Scoring;
import com.cascadia.game.Views.GameStages.*;
import com.cascadia.game.test.Assests;

public class ScoringScreen extends ScreenAdapter {
    final Cascadia cascadia;

    private MainGame mainGame;

    public Stage stage;
    private Viewport viewport;
    private AssetManager assetManager;
    private Skin skin;
    private Table mainTable;

    Player[] players;
    Scoring[] scorings;
    //Animals
    int bearScoring;
    int buzzardScoring;
    int deerScoring;
    int foxScoring;
    int salmonScoring;
    int totalAnimalsScoring;
    //WildCards
    int dessertScoring;
    int forestScroing;
    int mountainScoring;
    int riverScoring;
    int wetLandScoring;
    int totalWildCardScoing;
    //total scoring
    int totalScoring;

    //Tables

    public GameplayButtonTable gameplayButtonTable;
    public CombinationTable combinationTable;
    public GameplayButtonTable playMenuStage;

    private Table scoringTable;

    public ScoringScreen(Cascadia cascadia) {
        this.cascadia = cascadia;
        this.mainGame = cascadia.getMainGame();
        this.assetManager = cascadia.assests.getAssetManager();
        skin = assetManager.get(Assests.SKIN);


        players = mainGame.getPlayers();
        scorings = mainGame.getScoring();

        //Tables
        //gameplayButtonTable = new GameplayButtonTable(cascadia, this);
        //combinationTable = new CombinationTable(cascadia);
        // mainBoardTable = new MainBoardTable(cascadia, this);

        //menuStage = new MenuStage(cascadia, this);
        // ruleCardsStage = new RuleCardsStage(cascadia, this);
        // playMenuStage = new PlayMenuStage(cascadia, this);
        // playersBoardsStage = new PlayersBoardsStage(cascadia, this);


    }

    private void PlayerScoring() {
        for (int i = 0; i < players.length; i++) {
            String playerName = players[i].getName();
            int spikes = players[i].getSpikes();
            setPlayerScoring(i);
            scoringTable.add(new Label(playerName, skin, "title"));
        }
        scoringTable.row();
        for (int i = 0; i < players.length; i++) {
            scoringTable.add(new Label(new String(String.valueOf(dessertScoring)), skin, "default"));
            scoringTable.row();
            scoringTable.add(new Label(new String(String.valueOf(forestScroing)), skin, "default"));
            scoringTable.row();
            scoringTable.add(new Label(new String(String.valueOf(mountainScoring)), skin, "default"));
            scoringTable.row();
            scoringTable.add(new Label(new String(String.valueOf(dessertScoring)), skin, "default"));
            scoringTable.row();
            scoringTable.add(new Label(new String(String.valueOf(riverScoring)), skin, "default"));
            scoringTable.row();
            scoringTable.add(new Label(new String(String.valueOf(wetLandScoring)), skin, "default"));
        }
    }

    private void setPlayerScoring(int index) {
        //Animals
        bearScoring = scorings[index].getBearScore();
        buzzardScoring = scorings[index].getBuzzardScore();
        deerScoring = scorings[index].getDeerScore();
        foxScoring = scorings[index].getFoxScore();
        salmonScoring = scorings[index].getSalmonScore();
        totalAnimalsScoring = scorings[index].getTotalAnimalsScore();
        //WildCards
        dessertScoring = scorings[index].getDesertScore();
        forestScroing = scorings[index].getForestScore();
        mountainScoring = scorings[index].getMountainScore();
        riverScoring = scorings[index].getRiverScore();
        wetLandScoring = scorings[index].getWetLandScore();
        totalWildCardScoing = scorings[index].getTotalWildCardsScore();
        //total scoring
        totalScoring = scorings[index].getTotalScore();
    }

    @Override
    public void show() {
        this.viewport = new ExtendViewport(1280, 700);
        stage = new Stage(viewport);
        Gdx.input.setInputProcessor(stage);

        stage.setDebugAll(true);

        //put the two methods from the constructor to show function
        scoringTable = new Table();
        PlayerScoring();

        mainTable = new Table();
        mainTable.setFillParent(true);

        stage.addActor(mainTable);

        // Table First Row
        mainTable.add();
        mainTable.add(addLogo()).width(250).height(81);
        mainTable.add();
        mainTable.add();
        mainTable.row();

        //Table Second Row
        mainTable.add();
        mainTable.add();
        mainTable.add();
        mainTable.add();
        mainTable.row();

        //Table Third Row
        mainTable.add();
        mainTable.add();
        mainTable.add();
        mainTable.add();
        mainTable.row();

        //Table Fourth Row
        mainTable.add(scoringTable);
        mainTable.add();
        mainTable.add();
        mainTable.add();
        mainTable.row();

    }


    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0.2f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act();
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height);
    }


    private TextButton addButton(String name) {
        TextButton button = new TextButton(name, skin);
        mainTable.add(button).padBottom(10).padLeft(5).padRight(5);
        return button;
    }

    private Image addLogo() {
        Image logo = new Image(new Texture("Logo.jpg"));
        return logo;
    }


    public Skin getSkin() {
        return skin;
    }
}
