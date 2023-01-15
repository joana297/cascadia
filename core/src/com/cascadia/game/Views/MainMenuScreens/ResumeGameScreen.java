package com.cascadia.game.Views.MainMenuScreens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.JsonValue;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.cascadia.game.Cascadia;
import com.cascadia.game.Views.MainMenuScreen;

import java.util.ArrayList;

import static com.badlogic.gdx.net.HttpRequestBuilder.json;

public class ResumeGameScreen implements Screen {
    public final Cascadia cascadia;
    Stage stage;
    TextButton backButton;
    TextButton[] games;

    public void readJsonFile()
    {
//        ArrayList<String> list = json.fromJson(ArrayList.class,
//                Gdx.files.internal("SavedGames/games.json"));
//        for (String v : list) {
//            System.out.println(list);
        //}
    }
    public ResumeGameScreen(Cascadia cascadia) {
        this.cascadia = cascadia;

        stage = new Stage(new ScreenViewport());
        //backButton = cascadia.createButton("Back", stage);
        //stage.getRoot().setPosition((cascadia.CANVAS_WIDTH / 2) - (backButton.getWidth() / 2), cascadia.CANVAS_HEIGHT / 2);
        backButton.setPosition(0, 0);
        games = new TextButton[2];
        createGames();
        addEvent();
        readJsonFile();
    }

    private void addEvent() {
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {
                if ((x <= stage.getRoot().getX() + backButton.getWidth()) && (x>=stage.getRoot().getX() )) {
                    if ((y <= stage.getRoot().getY()) && (y >= stage.getRoot().getY() - backButton.getHeight()))
                        cascadia.setScreen(new MainMenuScreen(cascadia));
                }
                float startY=stage.getRoot().getY()-backButton.getHeight()-10;
                float endY=stage.getRoot().getY()-backButton.getHeight()-10-games[0].getHeight();
                for(int i=0;i<games.length;i++)
                {
                    if ((x <= stage.getRoot().getX() + games[i].getWidth()) && (x>=stage.getRoot().getX() )) {
                        if ((y <= startY) && (y >= endY))
                            System.out.println("u clikced on the "+i+" item");
                        //    cascadia.setScreen(new MainMenuScreen(cascadia));
                        startY-=games[i].getHeight()-10;
                        endY-=games[i].getHeight()-10;
                    }
                }
                dispose();
                return true;
            }
        });
    }

    public void createGames() {
        int y = (int) (backButton.getHeight() + 10);
        for (int i = 0; i < games.length; i++) {
            //games[i] = cascadia.createButton("Game date or name", stage);

            games[i].setPosition(0, y);

            y += games[i].getHeight() + 10;
        }
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float v) {
       cascadia.setBackground();
        //cascadia.batch.begin();
        stage.draw();
        //cascadia.batch.end();
    }

    @Override
    public void resize(int i, int i1) {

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
