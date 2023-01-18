package com.cascadia.game.Controllers.Scoring.modeLogic.modes.ModeDLogic;

import com.cascadia.game.Controllers.GameLogic.Animal;
import com.cascadia.game.Controllers.Scoring.modeLogic.modes.Mode;
import com.cascadia.game.Controllers.Scoring.modeLogic.modes.ModeDLogic.*;

public class ModeD extends Mode {
    public ModeD(Animal[][] animals){
        super(animals);
    }
    @Override
    public int getBearScore() {
        BearD bearD=new BearD();
        return bearD.score;
    }

    @Override
    public int getBuzzardScore() {
        BuzzardD buzzardD=new BuzzardD();
        return buzzardD.score;
    }

    @Override
    public int getDeerScore() {
        DeerD deerD=new DeerD();
        return deerD.score;
    }

    @Override
    public int getFoxScore() {
        FoxD foxD=new FoxD();
        return foxD.score;
    }

    @Override
    public int getSalmonScore() {
        SalmonD salmonD=new SalmonD();
        return salmonD.score;
    }
}
