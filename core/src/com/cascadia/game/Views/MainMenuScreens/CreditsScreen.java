package com.cascadia.game.Views.MainMenuScreens;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.GameScreen;
import com.cascadia.game.Views.MainMenuScreen;
import com.cascadia.game.Views.ScoringScreen;
import com.cascadia.game.test.Assests;

public class CreditsScreen extends ScreenAdapter {
    final Cascadia cascadia;
    private Stage stage;
    private Viewport viewport;
    private AssetManager assetManager;
    private Skin skin;
    private Table mainTable;
    private Label headlineLabel;
    private Label textLabel;
     GameScreen gameScreen;
     ScoringScreen scoringScreen;

    public CreditsScreen(Cascadia cascadia,GameScreen gameScreen) {
        this.cascadia = cascadia;
        this.assetManager = cascadia.assests.getAssetManager();
        this.gameScreen=gameScreen;
        skin = assetManager.get(Assests.SKIN);
        createText();
    }

    public CreditsScreen(Cascadia cascadia, ScoringScreen scoringScreen) {
        this.cascadia = cascadia;
        this.assetManager = cascadia.assests.getAssetManager();
        this.scoringScreen=scoringScreen;
        skin = assetManager.get(Assests.SKIN);
        createText();
    }

    @Override
    public void show() {
        viewport = new ExtendViewport(1280, 700);
        stage = new Stage(viewport);
        Gdx.input.setInputProcessor(stage);

        mainTable = new Table(skin);
        mainTable.setFillParent(true);
        stage.addActor(mainTable);

        mainTable.add(headlineLabel).padBottom(10);
        mainTable.row();
        mainTable.add(textLabel);
        mainTable.row();
        addBackButton("Back").addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                //TODO
               if (gameScreen==null && scoringScreen == null) {
                   cascadia.setScreen(new MainMenuScreen(cascadia));
               } else if (gameScreen != null && scoringScreen == null) {
                   cascadia.setScreen(gameScreen);
               } else if (scoringScreen != null) {
                   cascadia.setScreen(scoringScreen);
               }



            }
        });

        mainTable.invalidate();
    }

    private TextButton addBackButton(String name) {
        TextButton button = new TextButton(name, skin);
        mainTable.add(button).width(100).padTop(50);
        mainTable.row();
        return button;
    }

    private void createText() {
        String headline = "CREDITS";
        String text = "Das Flatout Games CoLab für Cascadia besteht aus:\n" +
                "Randy Flynn: Autor, Entwicklung\n" +
                "David Iezzi: Entwicklung\n" +
                "Molly Johnson: Artdirection, Administration, Entwicklung, Marketing\n" +
                "Dylan Mangini: Grafikdesign, Marketing\n" +
                "Robert Melvin: Entwicklung, Administration, Logistik\n" +
                "Kevin Russ: Grafikdesign, Marketing, Entwicklung\n" +
                "Shawn Stankewich: Projektmanagement, Produktion, Entwicklung, Marketing\n" +
                "Solo-Variante: Shawn Stankewich\n" +
                "Szenarien und Herausforderungen: Randy Flynn, Robert Melvin, Shawn Stankewich";

        headlineLabel = new Label(headline, skin, "title");
        textLabel = new Label(text, skin, "default");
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
