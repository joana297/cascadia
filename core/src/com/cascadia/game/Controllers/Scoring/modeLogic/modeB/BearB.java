package com.cascadia.game.Controllers.Scoring.modeLogic.modeB;

import com.cascadia.game.Controllers.GameLogic.Animal;
import com.cascadia.game.Controllers.Scoring.modeLogic.Mode;

public class BearB extends Mode {
    @Override
    public boolean insert(Animal animal) {
        return false;
    }

    @Override
    public int scoring() {
        return 0;
    }
}
