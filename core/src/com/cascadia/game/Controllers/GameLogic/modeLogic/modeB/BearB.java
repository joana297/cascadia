package com.cascadia.game.Controllers.GameLogic.modeLogic.modeB;

import com.cascadia.game.Controllers.GameLogic.Animal;
import com.cascadia.game.Controllers.GameLogic.modeLogic.Mode;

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
