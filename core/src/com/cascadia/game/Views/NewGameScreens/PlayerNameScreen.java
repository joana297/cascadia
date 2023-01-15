package com.cascadia.game.Views.NewGameScreens;

import com.badlogic.gdx.*;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.*;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Controllers.GameLogic.MainGame;
import com.cascadia.game.Controllers.GameLogic.Player;
import com.cascadia.game.Views.MainMenuScreen;
import com.cascadia.game.test.Assests;
import com.sun.tools.javac.comp.Enter;
import com.sun.tools.javac.util.Context;

public class PlayerNameScreen extends ScreenAdapter {
    final Cascadia cascadia;
    private MainGame mainGame;
    private Stage stage;
    private Viewport viewport;
    private AssetManager assetManager;
    private Skin skin;
    private Table mainTable;
    private int playerNumber;
    private Player[] players;
    private TextField[] textFields;


    public PlayerNameScreen(Cascadia cascadia) {
        this.cascadia = cascadia;
        this.mainGame = cascadia.getMainGame();
        this.playerNumber = mainGame.getPlayers().length;
        this.players = new Player[playerNumber];
        this.textFields = new TextField[playerNumber];

        this.assetManager = cascadia.assests.getAssetManager();
        skin = assetManager.get(Assests.SKIN);
    }

    @Override
    public void show() {
        viewport = new ExtendViewport(1280, 700);
        stage = new Stage(viewport);
        mainTable = new Table();

        mainTable.setFillParent(true);

        stage.addActor(mainTable);

        addButton("Next").addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                for (int i = 0; i < playerNumber; i++) {
                    mainGame.createNewPlayer(i, textFields[i].getText(), mainGame.getStartcardList().getStartcard());
                }

                //TO DO: for-Schleife nur zum Testen
                for (int i = 0; i < players.length; i++) {
                    System.out.println(mainGame.getPlayers()[i].getName());
                }

                cascadia.setScreen(new ModeScreen(cascadia));
            }
        });

        for (int i = 0; i < playerNumber; i++) {
            String s = "Player " + (i+1);
            textFields[i] = addTextField(s);
        }

        addBackButton("Back").addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                cascadia.setScreen(new PlayerNumberScreen(cascadia));
            }
        });

        Gdx.input.setInputProcessor(stage);
    }


    private TextButton addButton(String name) {
        TextButton button = new TextButton(name, skin);
        mainTable.add(button).fillX().padBottom(50);
        mainTable.row();
        return button;
    }

    private TextButton addBackButton(String name) {
        TextButton button = new TextButton(name, skin);
        mainTable.add(button).fillX().padTop(50);
        mainTable.row();
        return button;
    }

    private TextField addTextField(String name) {
        TextField field = new TextField(name, skin);
        mainTable.add(field).fillX().padBottom(10);
        mainTable.row();
        return field;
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
}
