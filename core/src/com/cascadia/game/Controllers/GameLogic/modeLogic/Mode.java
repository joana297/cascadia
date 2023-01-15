package com.cascadia.game.Controllers.GameLogic.modeLogic;

import com.cascadia.game.Controllers.GameLogic.Animal;

public abstract class Mode {
  public   static int count=0;
    public abstract boolean insert(Animal animal);
    public abstract int scoring();

}
