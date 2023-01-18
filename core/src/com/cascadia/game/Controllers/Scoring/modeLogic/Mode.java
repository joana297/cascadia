package com.cascadia.game.Controllers.Scoring.modeLogic;

import com.cascadia.game.Controllers.GameLogic.Animal;

public  abstract class Mode {
  public   static int count=0;
  public Animal[][] animals;
  protected Mode(Animal[][] animals)
  {
    this.animals=animals;
    System.out.println("kjkejb");
  }

  public abstract   int getBearScore();
  public abstract int getBuzzardScore();
  public abstract int getDeerScore();
  public abstract int getFoxScore();
  public abstract int getSalmonScore();
}
