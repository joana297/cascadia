package com.cascadia.game.Views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Controllers.GameLogic.MainGame;
import com.cascadia.game.Views.MainMenuScreens.CreditsScreen;
import com.cascadia.game.Views.MainMenuScreens.ResumeGameScreen;
import com.cascadia.game.Views.MainMenuScreens.SettingsScreen;
import com.cascadia.game.Views.NewGameScreens.PlayerNumberScreen;
import com.cascadia.game.test.Assests;

public class MainMenuScreen extends ScreenAdapter {
    final Cascadia cascadia;
    private Stage stage;
    private Viewport viewport;
    private AssetManager assetManager;
    private Skin skin;
    private Table mainTable;

    public MainMenuScreen(Cascadia cascadia) {
        this.cascadia = cascadia;
        this.assetManager = cascadia.assests.getAssetManager();
        skin = assetManager.get(Assests.SKIN);
    }

    @Override
    public void show() {
        viewport = new ExtendViewport(1280, 700);
        stage = new Stage(viewport);
        Gdx.input.setInputProcessor(stage);

        //adds a Table to the stage
        mainTable = new Table();
        mainTable.setFillParent(true);
        stage.addActor(mainTable);

        addButton("Play").addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("Play the game");
                cascadia.setMainGame(new MainGame(cascadia));
                cascadia.setScreen(new PlayerNumberScreen(cascadia));
            }
        });
        addButton("Resume Game").addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("Resume a game");
                cascadia.setScreen(new ResumeGameScreen(cascadia));
            }
        });
        addButton("Settings").addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("Settings clicked");
                cascadia.setScreen(new SettingsScreen(cascadia));
            }
        });
        addButton("Credits").addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("Credits clicked");
                cascadia.setScreen(new CreditsScreen(cascadia, (GameScreen) null));
            }
        });
        addButton("Quit").addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                Gdx.app.exit();
            }
        });


    }


    /**
     * adds a TextButton to the mainTable of the Screen
     * @param name
     * @return
     */
    private TextButton addButton(String name) {
        TextButton button = new TextButton(name, skin);
        mainTable.add(button).fillX().padBottom(10);
        mainTable.row();
        return button;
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
