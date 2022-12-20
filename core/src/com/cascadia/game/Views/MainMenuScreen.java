package com.cascadia.game.Views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.MainMenuScreens.CreditsScreen;
import com.cascadia.game.Views.MainMenuScreens.ResumeGameScreen;
import com.cascadia.game.Views.MainMenuScreens.SettingsScreen;
import com.cascadia.game.Views.NewGameScreens.PlayerNumberScreen;

public class MainMenuScreen implements Screen {
    final Cascadia cascadia;

    private TextButton settings;
    private TextButton credits;
    private TextButton newGame;
    private TextButton resumeGame;
    private final Stage menu;

    private final int distanceBetweenButtons = 10;

    /**
     * create menu buttons and attached it to the menu (stage)
     */
    public void createMainMenu() {
        //Setting button
        settings = cascadia.createButton("Settings", menu);
        settings.setPosition(0, 0);
        //newGame button
        newGame = cascadia.createButton("Play", menu);
        newGame.setPosition(0, settings.getHeight() + distanceBetweenButtons);
        //resumeGame button
        resumeGame = cascadia.createButton("Resume Game", menu);
        resumeGame.setPosition(0, settings.getHeight() * 2 + distanceBetweenButtons * 2);
        //Credits button
        credits = cascadia.createButton("Credits", menu);
        credits.setPosition(0, settings.getHeight() * 3 + distanceBetweenButtons * 3);

        menu.getRoot().setPosition(cascadia.CANVAS_WIDTH / 2 - settings.getWidth() / 2, cascadia.CANVAS_HEIGHT / 2);

    }


    public void addEvents() {
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {
                //on Click go to Settings Screen
                if ((x >= menu.getRoot().getX()) && (x < menu.getRoot().getX() + settings.getWidth())) {
                    if ((y <= menu.getRoot().getY()) && (y >= menu.getRoot().getY() - settings.getHeight())) {
                        cascadia.setScreen(new SettingsScreen(cascadia));
                    }
                }
                //on Click lunch  newGame (go to input player number screen )
                if ((x >= menu.getRoot().getX()) && (x < menu.getRoot().getX() + newGame.getWidth())) {
                    if ((y <= menu.getRoot().getY() - settings.getHeight() - distanceBetweenButtons) && (y >= menu.getRoot().getY() - settings.getHeight() - distanceBetweenButtons - newGame.getHeight())) {
                        cascadia.setScreen(new PlayerNumberScreen(cascadia));
                    }
                }
                //on Click go to resume Game Screen
                if ((x >= menu.getRoot().getX()) && (x < menu.getRoot().getX() + resumeGame.getWidth())) {
                    if ((y <= menu.getRoot().getY() - settings.getHeight() - newGame.getHeight() - distanceBetweenButtons * 2) && (y >= menu.getRoot().getY() - settings.getHeight() - newGame.getHeight() - distanceBetweenButtons * 2 - resumeGame.getHeight())) {
                        cascadia.setScreen(new ResumeGameScreen(cascadia));
                    }
                }
                //on Click go to credits Screen
                if ((x >= menu.getRoot().getX()) && (x < menu.getRoot().getX() + credits.getWidth())) {
                    if ((y <= menu.getRoot().getY() - settings.getHeight() - newGame.getHeight() - resumeGame.getHeight() - distanceBetweenButtons * 3) && (y >= menu.getRoot().getY() - settings.getHeight() - newGame.getHeight() - resumeGame.getHeight() - distanceBetweenButtons * 3 - credits.getHeight())) {
                        {
                            cascadia.setScreen(new CreditsScreen(cascadia));
                        }
                    }
                }
                dispose();
                return true;
            }

        });
    }

    public MainMenuScreen(Cascadia cascadia) {
        this.cascadia = cascadia;
        menu = new Stage(new ScreenViewport());
        createMainMenu();
        addEvents();

    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0.2f, 1);
        cascadia.batch.begin();
        menu.draw();
        cascadia.batch.end();


    }


    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {

    }
}
