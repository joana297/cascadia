package com.cascadia.game.GameViewClassesRelated;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.HexagonalTiledMapRenderer;
import com.cascadia.game.Views.GameScreen;

public class Player {
    public int id;
    public String name;
    public HexagonalTiledMapRenderer board;
    public boolean isMain;
    public TiledMap map;

    public HexagonalTiledMapRenderer getMap(int x, int y, int width, int height) {
        OrthographicCamera camera = new OrthographicCamera();
        HexagonalTiledMapRenderer tmr;
        camera.setToOrtho(false, width, height);
        camera.position.set(x, y, 0);

        camera.update();
         map = new TmxMapLoader().load("CascadiaMap.tmx");
        tmr = new HexagonalTiledMapRenderer(map);
        tmr.setView(camera);
        return tmr;
    }


}

