package com.cascadia.game.Controllers.GameLogic.modeLogic.ModeA;

import com.cascadia.game.Controllers.GameLogic.Animal;
import com.cascadia.game.Controllers.GameLogic.modeLogic.Mode;

public class ElkA extends Mode {
    @Override
    public boolean insert(Animal animal) {
        return false;
    }

    @Override
    public int scoring() {
        switch (count)
        {
            case 1: return 2;
            case 2: return 5;
            case 3: return 9;
            case 4: return 13;

            default:return 0;
        }
    }
}
