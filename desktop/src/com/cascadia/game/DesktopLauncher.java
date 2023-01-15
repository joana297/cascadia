package com.cascadia.game;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.graphics.Color;
import com.cascadia.game.test.TestGame;

// Please note that on macOS your application needs to be started with the -XstartOnFirstThread JVM argument
public class DesktopLauncher {

    public static final int CANVAS_WIDTH = 1500;
    public static final int CANVAS_HEIGHT = 900;

    public static void main(String[] arg) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setForegroundFPS(60);
        config.setTitle("Cascadia");
        config.setWindowedMode(1500, 900);
        config.setInitialBackgroundColor(Color.WHITE);

        new Lwjgl3Application(new Cascadia(), config);
        // new Lwjgl3Application(new intro(), config);

        //ToDo: Test Buttons with eventlistener: Uncomment the line below and comment line 21 out
         //new Lwjgl3Application(new TestGame());
    }


}

