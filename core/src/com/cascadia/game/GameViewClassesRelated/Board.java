package com.cascadia.game.GameViewClassesRelated;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.ui.Button;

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
    public boolean showFreeField()
    {
        return true;
    }





}
