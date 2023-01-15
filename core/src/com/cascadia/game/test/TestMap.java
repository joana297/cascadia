package com.cascadia.game.test;

import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.HexagonalTiledMapRenderer;

public class TestMap {
    private TiledMap tiledMap;


    public TestMap() {

    }

    public HexagonalTiledMapRenderer setupMap() {
        tiledMap = new TmxMapLoader().load("Map/map.tmx");
        return new HexagonalTiledMapRenderer(tiledMap);
    }
}
