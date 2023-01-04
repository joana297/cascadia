package com.cascadia.game.Controllers.GameLogic;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

public class Player {
    public int id;
    public String name;
    public boolean isMain;
    public int spike=0;
   public Board board;

    public Player(int id,String name){
        this.id=id;
        this.name=name;
        board=new Board();
    }

    public void handleInput() {
        if (Gdx.input.isKeyPressed(Input.Keys.A)) {
//            System.out.println("f,jehf");
//            camera.zoom += 0.02;
//            camera.update();
        }
    }

    public void zoomIN() {
//        camera.zoom = 5;
//        camera.update();
    }
}

