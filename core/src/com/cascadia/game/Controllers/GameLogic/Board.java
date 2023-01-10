package com.cascadia.game.Controllers.GameLogic;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.HexagonalTiledMapRenderer;
import com.badlogic.gdx.maps.tiled.tiles.StaticTiledMapTile;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.cascadia.game.Controllers.GameLogic.BoardLogic.TiledMapStage;

public class Board {
    int width,height;
    int posX,posY;
    Startcard startcard;
    //Wildcard[] wildcard = new Wildcard[20];
    Button buttonRotate;
    Button buttonSet;
    Button buttonCancel;
    Button buttonUndo;
    Button buttonPlus;
    Button buttonMinus;
    Button buttonDel;
    Texture texture;


    //TODO
    public HexagonalTiledMapRenderer boardRender;
    public TiledMap map;
    public OrthographicCamera camera;
    public Stage boardStage ;

//    public Board(Startcard startcard)
    public Board()
    {
//        wildcards = new Wildcard[20][20];
//        wildcards[10][10] = startcard.getWildcard(0);
//        wildcards[10][11] = startcard.getWildcard(1);
//        wildcards[11][11] = startcard.getWildcard(2);

    
        boardStage=new Stage();

    }
    public Stage getMap(int x, int y, int width, int height) {
        //Camera
        camera = new OrthographicCamera();
        camera.setToOrtho(false, width, height);
        camera.position.set(x, y, 0);
        camera.update();
        //Initialize map
        map = new TmxMapLoader().load("CascadiaMap.tmx");
        boardRender = new HexagonalTiledMapRenderer(map);
        boardRender.setView(camera);

        //Stage
        boardStage.getViewport().setCamera(camera);
        boardStage= new TiledMapStage(map,this);
        boardStage.getViewport().setCamera(camera);
        return boardStage;
    }

    /**
     * Add 3 WildCards in the middle
     *
     */
    public void addStartCard() {

        TiledMapTileLayer layer = (TiledMapTileLayer) map.getLayers().get(0);

        TiledMapTileLayer.Cell cell = layer.getCell(layer.getWidth() / 2, layer.getHeight() / 2);
        cell.setTile(new StaticTiledMapTile(new TextureRegion(new Texture("WildCard/tile2.png"))));

        TiledMapTileLayer.Cell cell2 = layer.getCell(layer.getWidth() / 2 - 1, layer.getHeight() / 2 - 1);
        cell2.setTile(new StaticTiledMapTile(new TextureRegion(new Texture("WildCard/tile2.png"))));

        TiledMapTileLayer.Cell cell3 = layer.getCell(layer.getWidth() / 2 - 1, layer.getHeight() / 2);
        cell3.setTile(new StaticTiledMapTile(new TextureRegion(new Texture("WildCard/tile2.png"))));

    }
    public boolean showFreeField() {
        return true;
    }





}
