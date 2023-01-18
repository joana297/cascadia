package com.cascadia.game.Controllers.Scoring.modeLogic.modes.ModeALogic;

import com.cascadia.game.Controllers.GameLogic.Animal;
import com.cascadia.game.Controllers.Scoring.modeLogic.modes.Mode;
import com.cascadia.game.Controllers.Scoring.modeLogic.modes.ModeALogic.*;

public class ModeA extends Mode {

public ModeA(Animal[][] animals){
    super(animals);
}
    @Override
    public int getBearScore() {
        BearA bearA=new BearA();
        return bearA.score;
    }

    @Override
    public int getBuzzardScore() {
        BuzzardA buzzardA=new BuzzardA();
        return buzzardA.score;
    }

    @Override
    public int getDeerScore() {
        DeerA deerA=new DeerA();
        return deerA.score;
    }

    @Override
    public int getFoxScore() {
        FoxA foxA=new FoxA();
        return foxA.score;
    }

    @Override
    public int getSalmonScore() {
        SalmonA salmonA=new SalmonA();
        return salmonA.score;
    }
}
