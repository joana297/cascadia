package com.cascadia.game.Controllers.GameLogic;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.TextureData;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.HexagonalTiledMapRenderer;
import com.badlogic.gdx.maps.tiled.tiles.StaticTiledMapTile;
import com.cascadia.game.Views.GameScreen;

public class Player {
    public int id;
    public String name;
    public HexagonalTiledMapRenderer board;
    public boolean isMain;
    public TiledMap map;
    public OrthographicCamera camera;
    public int spike=0;

    public HexagonalTiledMapRenderer getMap(int x, int y, int width, int height) {
        camera = new OrthographicCamera();
        HexagonalTiledMapRenderer tmr;
        camera.setToOrtho(false, width, height);
        camera.position.set(x, y, 0);
        camera.update();
        map = new TmxMapLoader().load("CascadiaMap.tmx");
        tmr = new HexagonalTiledMapRenderer(map);
        tmr.setView(camera);
        return tmr;
    }

    public void addStartCard() {

        TiledMapTileLayer layer = (TiledMapTileLayer) map.getLayers().get(0);

        TiledMapTileLayer.Cell cell = layer.getCell(layer.getWidth() / 2, layer.getHeight() / 2);
        cell.setTile(new StaticTiledMapTile(new TextureRegion(new Texture("WildCard/tile2.png"))));

        TiledMapTileLayer.Cell cell2 = layer.getCell(layer.getWidth() / 2 - 1, layer.getHeight() / 2 - 1);
        cell2.setTile(new StaticTiledMapTile(new TextureRegion(new Texture("WildCard/tile2.png"))));

        TiledMapTileLayer.Cell cell3 = layer.getCell(layer.getWidth() / 2 - 1, layer.getHeight() / 2);
        cell3.setTile(new StaticTiledMapTile(new TextureRegion(new Texture("WildCard/tile2.png"))));
    }

    public void handleInput() {
        if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            System.out.println("f,jehf");
            camera.zoom += 0.02;
            camera.update();
        }
    }

    public void zoomIN() {
        camera.zoom = 5;
        camera.update();
    }
}

