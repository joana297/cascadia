package com.cascadia.game.Controllers.Scoring.modeLogic.modes.ModeBLogic;

import com.cascadia.game.Controllers.GameLogic.Animal;
import com.cascadia.game.Controllers.Scoring.modeLogic.modes.Mode;
import com.cascadia.game.Controllers.Scoring.modeLogic.modes.ModeBLogic.*;

public class ModeB extends Mode {
    public ModeB(Animal[][] animals){
        super(animals);
    }
    @Override
    public int getBearScore() {
        BearB bearB=new BearB();
        return bearB.score;
    }

    @Override
    public int getBuzzardScore() {
        BuzzardB buzzardB=new BuzzardB();
        return buzzardB.score;
    }

    @Override
    public int getDeerScore() {
        DeerB deerB=new DeerB();
        return deerB.score;
    }

    @Override
    public int getFoxScore() {
        FoxB foxB=new FoxB();
        return foxB.score;
    }

    @Override
    public int getSalmonScore() {
        SalmonB salmonB=new SalmonB();
        return salmonB.score;
    }
}
