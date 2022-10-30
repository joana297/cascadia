package com.cascadia.game;

import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import sun.jvm.hotspot.HelloWorld;

public class GameScreen extends ScreenAdapter {
 private    OrthographicCamera camera;
 private SpriteBatch batch;
 private HelloWorld world;

    public GameScreen(OrthographicCamera camera)
    {
       this.camera=camera;
    }
}
