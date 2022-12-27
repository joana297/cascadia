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

    public MainMenuScreen(Cascadia cascadia) {
        this.cascadia = cascadia;
        menu = new Stage(new ScreenViewport());
        createMainMenu();
        addEvents();

    }
    /**
     * create menu buttons and attached it to the menu (stage)
     */
    public void createMainMenu() {

        //Setting button
        settings = cascadia.createButton("Settings", menu);
        settings.setPosition(0, 0);

        //
        float buttonY = (settings.getHeight() + distanceBetweenButtons);
        //newGame button
        newGame = cascadia.createButton("Play", menu);
        newGame.setPosition(0, buttonY);
        //resumeGame button
        resumeGame = cascadia.createButton("Resume Game", menu);
        resumeGame.setPosition(0, buttonY * 2);
        //Credits button
        credits = cascadia.createButton("Credits", menu);
        credits.setPosition(0, buttonY * 3);
        //set Stage position in the center of the screen
        menu.getRoot().setPosition(cascadia.CANVAS_WIDTH / 2 - settings.getWidth() / 2, cascadia.CANVAS_HEIGHT / 2);

    }


    public void addEvents() {
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {
                //initialize X and Y
                int startX = (int) menu.getRoot().getX();
                int endX = (int) (menu.getRoot().getX() + settings.getWidth());

                int buttonHeight = (int) settings.getHeight();
                int startY = (int) menu.getRoot().getY();
                int endY = (int) (menu.getRoot().getY() - buttonHeight);

                //on Click go to Settings Screen
                if ((x >= startX) && (x < endX)) {
                    if ((y <= startY) && (y >= endY)) {
                        cascadia.setScreen(new SettingsScreen(cascadia));
                    }
                    //on Click lunch  newGame (go to input player number screen )
                    startY = endY - distanceBetweenButtons;
                    endY = startY - buttonHeight;
                    if ((y <= startY) && (y >= endY)) {
                        cascadia.setScreen(new PlayerNumberScreen(cascadia));
                    }
                    //on Click go to resume Game Screen
                    startY = endY - distanceBetweenButtons;
                    endY = startY - buttonHeight;
                    if ((y <= startY) && (y >= endY)) {
                        cascadia.setScreen(new ResumeGameScreen(cascadia));
                    }
                    //on Click go to credits Screen
                    startY = endY - distanceBetweenButtons;
                    endY = startY - buttonHeight;
                    if ((y <= startY) && (y >= endY)) {
                        cascadia.setScreen(new CreditsScreen(cascadia));
                    }
                }
                dispose();
                return true;
            }
        });
    }




    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        cascadia.setBackground();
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
