package com.cascadia.game.Views.GameStages;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Controllers.SaveAGame;
import com.cascadia.game.Views.GameScreen;
import com.cascadia.game.Views.IntroScreen;
import com.cascadia.game.Views.MainMenuScreens.SettingsScreen;
import com.cascadia.game.Views.ScoringScreen;

import java.util.ArrayList;

public class MenuStage extends Actor {
    Cascadia cascadia;
    GameScreen gameScreen;
    private ExtendViewport viewport;
    private Stage stage;
    private Table mainTable;

    private ArrayList<TextButton> allTextButtons;

    private float stageWidth = 210 *4;
    private float stageHeight = 50;

    public MenuStage(Cascadia cascadia, GameScreen screen)  {
        this.cascadia = cascadia;
        this.gameScreen = screen;
        this.allTextButtons = new ArrayList<TextButton>();

        mainTable = new Table();
        mainTable.setPosition((float)((1280-stageWidth)/2), 50f);

        addButton("Undo Step", true).addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("Undo Step");
            }
        });
        addButton("Replace Animals", true).addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("Replace Animals");
            }
        });
        addButton("Dispose Animal", true).addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("Dispose Animal");
            }
        });

        addButton("Next Player", true).addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("Next Player");
            }
        });
    }


    private TextButton addButton(String name, boolean disabled) {
        TextButton button = new TextButton(name, gameScreen.getSkin());
        button.setDisabled(disabled);
        this.stageHeight = button.getHeight();
        allTextButtons.add(button);
        mainTable.add(button).width(200).padBottom(10).padLeft(5).padRight(5);
        return button;
    }

}
