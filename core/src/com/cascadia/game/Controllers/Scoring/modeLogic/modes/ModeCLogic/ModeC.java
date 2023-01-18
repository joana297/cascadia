package com.cascadia.game.Controllers.Scoring.modeLogic.modes.ModeCLogic;

import com.cascadia.game.Controllers.GameLogic.Animal;
import com.cascadia.game.Controllers.Scoring.modeLogic.modes.Mode;
import com.cascadia.game.Controllers.Scoring.modeLogic.modes.ModeCLogic.*;

public class ModeC extends Mode {
    public ModeC(Animal[][] animals){
        super(animals);
    }
    @Override
    public int getBearScore() {
        BearC bearC=new BearC();
        return bearC.score;
    }

    @Override
    public int getBuzzardScore() {
        BuzzardC buzzardC=new BuzzardC();
        return buzzardC.score;
    }

    @Override
    public int getDeerScore() {
        DeerC deerC=new DeerC();
        return deerC.score;
    }

    @Override
    public int getFoxScore() {
        FoxC foxC=new FoxC();
        return foxC.score;
    }

    @Override
    public int getSalmonScore() {
        SalmonC salmonC=new SalmonC();
        return salmonC.score;
    }
}
