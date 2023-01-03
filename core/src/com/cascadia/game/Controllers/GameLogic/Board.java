package com.cascadia.game.Controllers.GameLogic;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.ui.Button;

public class Board {
    int width,height;
    int posX,posY;
    Button buttonRotate;
    Button buttonSet;
    Button buttonCancel;
    Button buttonUndo;
    Button buttonPlus;
    Button buttonMinus;
    Button buttonDel;
    Texture texture;


    Startcard startcard;
    Wildcard[][] wildcards;
    Wildcard[][] free;


    public Board(Startcard startcard) {
        wildcards = new Wildcard[20][20];
        wildcards[10][10] = startcard.getWildcard(0);
        wildcards[10][11] = startcard.getWildcard(1);
        wildcards[11][11] = startcard.getWildcard(2);
    }


    public boolean showFreeField() {
        return true;
    }





}
