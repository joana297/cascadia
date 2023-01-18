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
import com.cascadia.game.Views.GameStages.*;
import com.cascadia.game.Views.MainMenuScreens.CreditsScreen;
import com.cascadia.game.test.Assests;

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
    public BoardTable boardTable;
    public RuleCardTable ruleCardTable;


    public GameScreen(Cascadia cascadia) {
        this.cascadia = cascadia;
        this.mainGame = cascadia.getMainGame();
        this.batch = new SpriteBatch();

        this.assetManager = cascadia.assests.getAssetManager();
        skin = assetManager.get(Assests.SKIN);

        //Tables
        gameplayButtonTable = new GameplayButtonTable(cascadia, this);
        boardTable = new BoardTable(cascadia, this);
        combinationTable = new CombinationTable(cascadia, this);
        ruleCardTable = new RuleCardTable(cascadia);
    }

    public void update() {
        boardTable.update();
        combinationTable.getCombination();
        show();
    }

    @Override
    public void show() {
        this.viewport = new ExtendViewport(1280, 700);
        stage = new Stage(viewport);
        Gdx.input.setInputProcessor(stage);

        //stage.setDebugAll(true);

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
        GameScreen gameScreen=this;
        creditsButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("Credits clicked");
                //TODO
                cascadia.setScreen(new CreditsScreen(cascadia,gameScreen));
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

    private HorizontalGroup addSpikeButtons() {
        HorizontalGroup group = new HorizontalGroup();
        TextButton disposeButton = new TextButton("Dispose Animals", skin);
        disposeButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("Dispose Animals");
            }
        });
        group.addActor(disposeButton);

        TextButton noCombiButton = new TextButton("Resolve combi", skin);
        noCombiButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("Dispose Animals");
            }
        });
        group.addActor(noCombiButton);
        group.space(5);
        return group;
    }
}
