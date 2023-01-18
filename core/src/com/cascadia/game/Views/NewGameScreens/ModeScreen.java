package com.cascadia.game.Views.NewGameScreens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Enum.ModeEnum;
import com.cascadia.game.Views.GameScreen;
import com.cascadia.game.test.Assests;

public class ModeScreen extends ScreenAdapter {
    final Cascadia cascadia;
    private Stage stage;
    private Viewport viewport;
    private AssetManager assetManager;
    private Skin skin;
    private Table mainTable;



    public ModeScreen(Cascadia cascadia) {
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

        mainTable.add(new Label("SELECT GAME MODE", skin, "title")).padBottom(20);
        mainTable.row();

        for (ModeEnum mode : ModeEnum.values()) {
            String s;
            if (mode == ModeEnum.EASY) {
                s = "Mode: easy";
            } else {
                s = "Mode: " + mode.toString();
            }
            addButton(s).addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    cascadia.getMainGame().setMode(mode);
                    cascadia.setScreen(new GameScreen(cascadia));
                }
            });
        }


        addBackButton("Back").addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                cascadia.getMainGame().setPlayers(null);
                cascadia.setScreen(new PlayerNumberScreen(cascadia));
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
        mainTable.add(button).width(150).padBottom(10);
        mainTable.row();
        return button;
    }

    /**
     * adds a TextButton (with more Padding on the top) to the mainTable of the Screen
     * @param name
     * @return
     */
    private TextButton addBackButton(String name) {
        TextButton button = new TextButton(name, skin);
        mainTable.add(button).width(150).padTop(50);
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
