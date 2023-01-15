package com.cascadia.game.test;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.renderers.HexagonalTiledMapRenderer;
import com.badlogic.gdx.math.Vector3;


public class TestScreen extends ScreenAdapter {
    private AssetManager assetManager;
    private OrthographicCamera camera;
    private SpriteBatch batch;

    private HexagonalTiledMapRenderer renderer;
    private TestMap testMap;

    public TestScreen(AssetManager assetManager, OrthographicCamera camera) {
        this.assetManager = assetManager;
        this.camera = camera;
        //this.camera = new OrthographicCamera();
        //this.camera.setToOrtho(false, 100, 100);

        this.batch = new SpriteBatch();

        this.testMap = new TestMap();
        this.renderer = testMap.setupMap();
    }

    private void update() {
        cameraUpdate();
        batch.setProjectionMatrix(camera.combined);

        renderer.setView(camera);
    }

    private void cameraUpdate() {
        camera.update();
        renderer.setView(camera);
    }


    @Override
    public void render(float delta) {
        this.update();

        Gdx.gl.glClearColor(0.2f,0,0,1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        renderer.render();

        batch.begin();
        //render all Objects

        batch.end();
    }

}
