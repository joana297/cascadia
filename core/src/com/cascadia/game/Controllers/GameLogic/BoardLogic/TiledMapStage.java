package com.cascadia.game.Controllers.GameLogic.BoardLogic;

import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.scenes.scene2d.EventListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.cascadia.game.Controllers.GameLogic.Board;

public class TiledMapStage extends Stage {
    private TiledMap tiledMap;
    Board board;

    public TiledMapStage(TiledMap tiledMap, Board board) {
        this.tiledMap = tiledMap;
        this.board = board;
        for (MapLayer layer : tiledMap.getLayers()) {
            TiledMapTileLayer tiledLayer = (TiledMapTileLayer) layer;
            //  TiledMapTileLayer tiledLayer = (TiledMapTileLayer)  tiledMap.getLayers().get(1);
            createActorsForLayer(tiledLayer);
        }
    }

    private void createActorsForLayer(TiledMapTileLayer tiledLayer) {
        for (int x = 0; x < tiledLayer.getWidth(); x++) {
            for (int y = 0; y < tiledLayer.getHeight(); y++) {
                TiledMapTileLayer.Cell cell = tiledLayer.getCell(x, y);
                TiledMapActor actor = new TiledMapActor(tiledMap, tiledLayer, cell);

                actor.setBounds(x * tiledLayer.getTileWidth(),
                        y * tiledLayer.getTileHeight(),
                        tiledLayer.getTileWidth(),
                        tiledLayer.getTileHeight());
//actor.setBounds(x, y , 1, 1);
//                actor.setBounds(x * tiledLayer.getTileWidth(),
//                        y * tiledLayer.getTileHeight(),
//                        1,
//                       1);
                addActor(actor);
                EventListener eventListener = new TiledMapClickListener(actor,board);
                actor.addListener(eventListener);
            }
        }
    }
}
