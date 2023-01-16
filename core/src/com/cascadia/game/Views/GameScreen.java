package com.cascadia.game.Views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Controllers.GameLogic.MainGame;
import com.cascadia.game.Controllers.GameLogic.Player;
import com.cascadia.game.Views.GameStages.*;
import com.cascadia.game.Views.MainMenuScreens.CreditsScreen;
import com.cascadia.game.test.Assests;
import sun.tools.jconsole.Tab;

public class GameScreen extends ScreenAdapter {
    final Cascadia cascadia;

    private MainGame mainGame;
    private SpriteBatch batch;

    public Stage stage;
    private Viewport viewport;
    private AssetManager assetManager;
    private Skin skin;
    private Table mainTable;


    //Tables
    public GameplayButtonTable gameplayButtonTable;
    public CombinationTable combinationTable;
    public RuleCardTable ruleCardTable;


    //Player infos
    private Player currentPlayer;
    private Player[] otherPlayers;

    //Board Tables
    private BoardStack[] boardsStacks;
    private BoardStack mainBoard;
    private BoardStack[] otherBoards;


    public GameScreen(Cascadia cascadia) {
        this.cascadia = cascadia;
        this.mainGame = cascadia.getMainGame();
        this.batch = new SpriteBatch();

        this.assetManager = cascadia.assests.getAssetManager();
        skin = assetManager.get(Assests.SKIN);

        //Tables
        gameplayButtonTable = new GameplayButtonTable(cascadia, this);
        combinationTable = new CombinationTable(cascadia, this);
        ruleCardTable = new RuleCardTable(cascadia);

        //Players
        otherPlayers = new Player[mainGame.getPlayers().length-1];
        otherBoards = new BoardStack[otherPlayers.length];

    }

    public void update() {
        for (int i = 0; i < otherPlayers.length; i++) {
            if (mainGame.getCurrentPlayer() == otherPlayers[i]) {
                Player playerTemp = currentPlayer;
                currentPlayer = otherPlayers[i];
                otherPlayers[i] = playerTemp;
            }
        }
        for (int i = 0; i < otherPlayers.length; i++) {
            if (currentPlayer == otherPlayers[i]) {
                BoardStack boardTemp = mainBoard;
                mainBoard = otherBoards[i];
                otherBoards[i] = boardTemp;
            }
        }
        combinationTable.getCombination();
        show();
    }

    @Override
    public void show() {
        this.viewport = new ExtendViewport(1280, 700);
        stage = new Stage(viewport);
        Gdx.input.setInputProcessor(stage);

        stage.setDebugAll(true);


        mainTable = new Table();
        mainTable.setFillParent(true);
        mainTable.center();
        mainTable.pad(20);
        stage.addActor(mainTable);



        // Table First Row
        mainTable.add(addMenueButtonsLeft());
        mainTable.add(addLogo()).width(250).height(81).padBottom(20);
        mainTable.add(addMenueButtonsRight());
        mainTable.row();

        //Table Second Row
        mainTable.add();
        mainTable.add(gameplayButtonTable);
        mainTable.add();
        mainTable.row();

        //Table Third Row
        mainTable.add(combinationTable);
        mainTable.add(addBoards());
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
    private TextButton addButton(String name) {
        TextButton button = new TextButton(name, skin);
        mainTable.add(button).center();
        return button;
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
        creditsButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("Credits clicked");
                cascadia.setScreen(new CreditsScreen(cascadia));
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
    private Table addBoards() {
        boardsStacks = new BoardStack[mainGame.getPlayers().length];
        for (int i = 0; i < mainGame.getPlayers().length; i++) {
            boardsStacks[i] = new BoardStack(cascadia, this, mainGame.getPlayers()[i]);
        }

        Table boardTable = new Table().pad(20);
        Table otherBoardsTable = new Table();

        boardTable.add(boardsStacks[mainGame.getCurrentPlayer().getId()]).width(640).height(400).pad(0, 5, 0, 5);
        boardTable.row();

        int index = 0;
        for (int i = 0; i < mainGame.getPlayers().length; i++) {
            if (mainGame.getPlayers()[index] != mainGame.getCurrentPlayer()) {
                otherBoardsTable.add(boardsStacks[index]).width(200).height(100).pad(0,5,0,5);
            }
            index++;
        }
        boardTable.add(otherBoardsTable).fill().padTop(10);
        return boardTable;
    }

    //To Do: function to fill the boards in the table
}
