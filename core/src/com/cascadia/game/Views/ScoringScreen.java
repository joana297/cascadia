package com.cascadia.game.Views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Controllers.GameLogic.MainGame;
import com.cascadia.game.Controllers.GameLogic.Player;
import com.cascadia.game.Controllers.Scoring.modeLogic.Scoring;
import com.cascadia.game.Views.GameStages.*;
import com.cascadia.game.Views.MainMenuScreens.CreditsScreen;
import com.cascadia.game.Views.ScoringStages.ScoringTable;
import com.cascadia.game.test.Assests;

public class ScoringScreen extends ScreenAdapter {
    final Cascadia cascadia;
    private GameScreen gameScreen;
    private ScoringScreen scoringScreen;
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

    public TextButton nextPlayerButton;
    public BoardTable boardTable;
    public RuleCardTable ruleCardTable;
    private ScoringTable scoringTable;

    public ScoringScreen(Cascadia cascadia, GameScreen gameScreen) {
        this.cascadia = cascadia;
        this.mainGame = cascadia.getMainGame();
        this.gameScreen = gameScreen;
        this.scoringScreen = this;
        this.assetManager = cascadia.assests.getAssetManager();
        skin = assetManager.get(Assests.SKIN);


        players = mainGame.getPlayers();
        scorings = mainGame.getScoring();

        boardTable = gameScreen.boardTable;
        ruleCardTable = gameScreen.ruleCardTable;
    }

    public void update() {
        boardTable.update();
        show();
    }


    private void PlayerScoring() {
        for (int i = 0; i < players.length; i++) {
            String playerName = players[i].getName();
            int spikes = players[i].getSpikes();
            setPlayerScoring(i);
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

        //stage.setDebugAll(true);

        scoringTable = new ScoringTable(cascadia, this);

        //put the two methods from the constructor to show function
        PlayerScoring();

        mainTable = new Table();
        mainTable.setFillParent(true);
        stage.addActor(mainTable);

        // Table First Row
        mainTable.add(addMenueButtonsLeft());
        mainTable.add(addLogo()).width(250).height(81).padBottom(20);
        mainTable.add(addMenueButtonsRight());
        mainTable.row();

        //Table Second Row
        mainTable.add();
        createNextPlayerButton();
        mainTable.add(nextPlayerButton).right();
        mainTable.add();
        mainTable.row();

        //Table Third Row
        mainTable.add(scoringTable);
        mainTable.add(boardTable);
        mainTable.add(ruleCardTable);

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

    public Skin getSkin() {
        return skin;
    }
    private Image addLogo() {
        Image logo = new Image(new Texture("Logo.jpg"));
        return logo;
    }
    private Table addMenueButtonsLeft() {
        Table buttonTable = new Table();
        TextButton menueButton = new TextButton("Menue", skin);
        menueButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                cascadia.setScreen(new MainMenuScreen(cascadia));
            }
        });
        buttonTable.add(menueButton).left().padBottom(20);
        buttonTable.row();
        TextButton creditsButton = new TextButton("Credits", skin);
        ScoringScreen scoringScreen = this;
        creditsButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("Credits clicked");
                //TODO
                cascadia.setScreen(new CreditsScreen(cascadia,scoringScreen));
            }
        });
        buttonTable.add(creditsButton).left();
        return buttonTable;
    }
    private Table addMenueButtonsRight() {
        Table buttonTable = new Table();
        TextButton saveButton = new TextButton("Save", skin);
        saveButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("Saved Game");
            }
        });
        buttonTable.add(saveButton).right().padBottom(20);
        buttonTable.row();
        TextButton quitButton = new TextButton("Quit", skin);
        quitButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                Gdx.app.exit();
            }
        });
        buttonTable.add(quitButton).right();
        return buttonTable;
    }

    private void createNextPlayerButton() {
        nextPlayerButton = new TextButton("Next Player", scoringScreen.getSkin());
        nextPlayerButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                mainGame.setNextPlayerId();
                scoringScreen.update();
            }
        });
    }
}
